# Privacy Policy (Template)

> **How to use this template**: replace every bracketed `[...]` placeholder with your own
> information, and verify each statement matches the actual implementation before publishing.
>
> - App name: QingXin (清心) — [replace if renamed]
> - Developer / contact: [your email]
> - Effective date: [YYYY-MM-DD]

## 1. Overview

"QingXin" (the "App") is a habit-tracking and self-management tool. Your privacy matters to us.
The App is designed around one principle: **we do not collect, upload, or analyze any personal
information**.

## 2. What We Collect

**We collect nothing.**

- The App declares **no INTERNET permission** in its manifest, so it is technically incapable of
  sending data to any server.
- The App contains no advertising SDKs, analytics SDKs, or third-party tracking components.

## 3. Where Your Data Lives

All data you create stays **on your own device**:

| Data | Storage | Notes |
| --- | --- | --- |
| Relapse journal (triggers, notes, urge level) | On-device Room database | Readable only by the App |
| Daily mood entries | On-device Room database | Readable only by the App |
| Settings (theme, reminder time, etc.) | On-device DataStore | Readable only by the App |

- Uninstalling the App removes all of the above.
- If you enable OS-level backup, data may be included in your Google account or device
  manufacturer backup; you can disable app backup in system settings at any time.

## 4. Permissions

| Permission | Purpose | Required? |
| --- | --- | --- |
| `POST_NOTIFICATIONS` | Daily check-in reminder notifications | Optional — decline to disable reminders |

The App requests no other permissions: no network, contacts, location, or shared storage.

## 5. Export & Deletion

- **Export**: Settings → Data → Export produces a JSON file shared through the system share
  sheet. The export only happens when you trigger it; the developer never receives its contents.
- **Deletion**: uninstalling removes everything; individual entries can also be deleted in-app.

## 6. Children's Privacy

The App is not directed at children under 13 and does not collect age information. If you believe
a minor has provided personal information to us, contact us below — since no data is collected,
the remedy is typically guidance to uninstall the App.

## 7. Policy Changes

Material changes to this policy will be highlighted in-app or on this page. As the App works
offline, please check the app's release notes occasionally.

## 8. Contact

Questions about this privacy policy:

- Email: [your email]
- GitHub: [your GitHub profile]

---

*Last updated: [YYYY-MM-DD]*
