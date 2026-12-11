# Google Play declaration: Phone Cleaner AI Cleaner Pro (com.ar.smartphonecleaner)

## 1. Permissions Declaration Form: All files access (MANAGE_EXTERNAL_STORAGE)

Play Console shows this form during release. The Console's own list of permissions is the final word on what it asks for.

**Core functionality (use case):** File management

**Description of core functionality**

> Phone Cleaner AI Cleaner Pro is a storage manager and cleaner. Users browse the folders on their device, find the files taking up space, and delete the ones they choose. The app finds temporary files, APK installers, thumbnails, trash items and large files across shared storage.

**Why All files access is needed (why MediaStore and Storage Access Framework are not enough)**

> The app must read and delete files that other apps created, of any type (APK, temporary, log, document and archive files) across all of shared storage. MediaStore does not reliably expose these non-media files created by other apps. Storage Access Framework would require the user to pick folders one at a time and does not allow access to the storage root or the Download directory, so a whole-device storage scan and file browser cannot work with it.

**How access is requested and used**

> The app shows its own explanation screen first. Only after the user taps "Allow access" does it open Android's "All files access" settings page. Scanning happens on the device and files are not uploaded. Nothing is deleted until the user selects items and confirms. The user can turn the access off at any time in Settings.

**Instructions for app review**

> No account or login is needed. Open the app, finish the language and intro screens, tap "Clean" under Junk Files on Home, tap "Allow access", turn on "Allow access to manage all files", then return to the app. The scan starts; select items, tap Clean and confirm.

**Restricted content:** All functionality is available without special access.

**Video:** upload `videos/1_All_Files_Access_MANAGE_EXTERNAL_STORAGE.mp4` to YouTube as *Unlisted* and paste the link.

## 2. Store listing text (Google asks that the core feature is visible in the description)

> Phone Cleaner AI Cleaner Pro helps you manage your phone's storage. Browse your files and folders, find junk files, APK installers and large files, then delete what you no longer need. To scan and manage files across your storage, the app asks for All files access. Nothing is deleted without your confirmation.

## 3. Other permissions (no declaration form found for these)

Keep these ready in case a reviewer asks.

| Item | What to say |
|---|---|
| REQUEST_DELETE_PACKAGES | Apps Manager lets the user uninstall an app they pick. Android shows its own confirmation for every uninstall. |
| KILL_BACKGROUND_PROCESSES | Process Manager asks Android to stop background processes when the user taps "Free up memory". The system decides what actually ends. |
| Duplicate delete | Not a separate permission. The user reviews each group, one copy is kept, and Android or the app asks for confirmation before deleting. |

## 4. Risks to check before submitting

- Approval is Google's decision. Cleaner apps are not named in the list of permitted uses; "File management" is the closest fit.
- Do not present duplicate photo and video finding as the reason for All files access. Google lists media file access as a use that does not qualify.
- Android 14 and later let `killBackgroundProcesses` stop only the calling app's own processes. Do not claim in the store listing or videos that it boosts RAM or speeds up the phone.

Sources: https://support.google.com/googleplay/android-developer/answer/10467955 and https://support.google.com/googleplay/android-developer/answer/9214102

## 5. Videos (folder `videos/`)

| File | Use |
|---|---|
| 1_All_Files_Access_MANAGE_EXTERNAL_STORAGE.mp4 | The declaration form |
| 2_Uninstall_Apps_REQUEST_DELETE_PACKAGES.mp4 | Keep ready if a reviewer asks |
| 3_Process_Manager_KILL_BACKGROUND_PROCESSES.mp4 | Keep ready if a reviewer asks |
| 4_Duplicate_Photos_and_Videos_Delete.mp4 | Keep ready if a reviewer asks |

Recorded on an Android emulator (API 37) with sample files and sample apps. The release you upload must contain the same behaviour: the Internal storage crash fix and the delete confirmation dialogs.
