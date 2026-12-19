# Navigation

The app uses [Navigation 3](https://developer.android.com/guide/navigation/navigation-3) from Compose Multiplatform. Navigation is organised as a hierarchy of `NavDisplay` composables: it begins at the root, and each level may host nested `NavDisplay` composables, each managing its own back stack.

## Root

The root back stack has two entries:

| Entry | Description |
|---|---|
| [MainNavDisplay](../navigation/MainNavDisplay.md) | The start entry. Holds the bottom navigation bar and the tabs. |
| [CheckoutNavDisplay](../navigation/CheckoutNavDisplay.md) | Opens on top of `MainNavDisplay`. |
