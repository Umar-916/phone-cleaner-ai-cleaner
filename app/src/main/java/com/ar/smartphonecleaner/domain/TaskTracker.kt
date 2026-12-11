package com.ar.smartphonecleaner.domain

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class MainTask { JUNK, PROCESS, BATTERY }

enum class ExtraTask { AI, WHATSAPP, DUPLICATES }

object TaskTracker {
    private val _done = MutableStateFlow<Set<MainTask>>(emptySet())
    val done: StateFlow<Set<MainTask>> = _done.asStateFlow()

    private val _extras = MutableStateFlow<Set<ExtraTask>>(emptySet())
    val extras: StateFlow<Set<ExtraTask>> = _extras.asStateFlow()

    fun mark(task: MainTask) = _done.update { it + task }

    fun markExtra(task: ExtraTask) = _extras.update { it + task }

    private var hoorayShown = false

    fun onHoorayShown() { hoorayShown = true }

    /**
     * A round ends when the user is back on Home after seeing the Hooray screen (or after finishing
     * everything), so the next round offers AI, WhatsApp and Duplicates again. Extras done from Home
     * before a round reaches Hooray stay hidden in that round.
     */
    fun onHomeReached() {
        if (hoorayShown || isEverythingDone()) _extras.value = emptySet()
        hoorayShown = false
    }

    /** Main tasks that exist in this build: Process and Battery are off on the first build. */
    val enabledMain: List<MainTask> = MainTask.entries.filter {
        when (it) {
            MainTask.PROCESS -> com.ar.smartphonecleaner.core.common.Constants.PROCESS_BOOST_ENABLED
            MainTask.BATTERY -> com.ar.smartphonecleaner.core.common.Constants.BATTERY_MANAGER_ENABLED
            MainTask.JUNK -> true
        }
    }

    /** The tasks that must be done to show "congratulations": Process + Battery, or Junk when both are off. */
    private val required: List<MainTask> = enabledMain.filter { it != MainTask.JUNK }.ifEmpty { listOf(MainTask.JUNK) }

    fun isAllMainDone(done: Set<MainTask>): Boolean = required.all { it in done }

    /** Every required main task and every extra (AI, WhatsApp, Duplicates) has been finished. */
    fun isEverythingDone(): Boolean = isAllMainDone(_done.value) && _extras.value.containsAll(ExtraTask.entries)

    fun completesAll(main: MainTask? = null, extra: ExtraTask? = null): Boolean {
        val m = _done.value + listOfNotNull(main)
        val e = _extras.value + listOfNotNull(extra)
        return isAllMainDone(m) && e.containsAll(ExtraTask.entries)
    }
}
