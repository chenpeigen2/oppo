package com.android.wm.shell;

import com.android.aconfig.annotations.AconfigFlagAccessor;
import com.android.aconfig.annotations.AssumeFalseForR8;
import com.android.aconfig.annotations.AssumeTrueForR8;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class Flags {
    public static final String FLAG_ADD_ONE_OFF_HANDLER_LEASHES = "com.android.wm.shell.add_one_off_handler_leashes";
    public static final String FLAG_BBEV_SQUARE_CORNERS_FIX = "com.android.wm.shell.bbev_square_corners_fix";
    public static final String FLAG_BUBBLES_FIX_ISSUES_WITH_REPEATED_FOLD_UNFOLD = "com.android.wm.shell.bubbles_fix_issues_with_repeated_fold_unfold";
    public static final String FLAG_BUBBLE_DISMISS_MAGNETIZE_COLLISION_PREVENTION = "com.android.wm.shell.bubble_dismiss_magnetize_collision_prevention";
    public static final String FLAG_BUG_DONT_REMOVE_TASK_BUBBLE = "com.android.wm.shell.bug_dont_remove_task_bubble";
    public static final String FLAG_CONSOLIDATE_SPLIT_KEYBOARD_SHORTCUT_CONTROLLERS = "com.android.wm.shell.consolidate_split_keyboard_shortcut_controllers";
    public static final String FLAG_DISABLE_BUBBLE_ANYTHING_DESKTOP_WINDOWING = "com.android.wm.shell.disable_bubble_anything_desktop_windowing";
    public static final String FLAG_DISABLE_BUBBLE_SCRIM_LARGE_SCREENS = "com.android.wm.shell.disable_bubble_scrim_large_screens";
    public static final String FLAG_ENABLE_2X1_SPLIT = "com.android.wm.shell.enable_2x1_split";
    public static final String FLAG_ENABLE_AUTO_TASK_STACK_CONTROLLER = "com.android.wm.shell.enable_auto_task_stack_controller";
    public static final String FLAG_ENABLE_BUBBLE_ANYTHING = "com.android.wm.shell.enable_bubble_anything";
    public static final String FLAG_ENABLE_BUBBLE_BAR = "com.android.wm.shell.enable_bubble_bar";
    public static final String FLAG_ENABLE_BUBBLE_BAR_ON_PHONES = "com.android.wm.shell.enable_bubble_bar_on_phones";
    public static final String FLAG_ENABLE_BUBBLE_PINNING = "com.android.wm.shell.enable_bubble_pinning";
    public static final String FLAG_ENABLE_BUBBLE_STASHING = "com.android.wm.shell.enable_bubble_stashing";
    public static final String FLAG_ENABLE_BUBBLE_TO_FULLSCREEN = "com.android.wm.shell.enable_bubble_to_fullscreen";
    public static final String FLAG_ENABLE_BUBBLE_TRANSITION_PLANNER = "com.android.wm.shell.enable_bubble_transition_planner";
    public static final String FLAG_ENABLE_CREATE_ANY_BUBBLE = "com.android.wm.shell.enable_create_any_bubble";
    public static final String FLAG_ENABLE_FLEXIBLE_SPLIT = "com.android.wm.shell.enable_flexible_split";
    public static final String FLAG_ENABLE_FLEXIBLE_TWO_APP_SPLIT = "com.android.wm.shell.enable_flexible_two_app_split";
    public static final String FLAG_ENABLE_GSF = "com.android.wm.shell.enable_gsf";
    public static final String FLAG_ENABLE_MAGNETIC_SPLIT_DIVIDER = "com.android.wm.shell.enable_magnetic_split_divider";
    public static final String FLAG_ENABLE_NEW_BUBBLE_ANIMATIONS = "com.android.wm.shell.enable_new_bubble_animations";
    public static final String FLAG_ENABLE_OPTIONAL_BUBBLE_OVERFLOW = "com.android.wm.shell.enable_optional_bubble_overflow";
    public static final String FLAG_ENABLE_PIP2 = "com.android.wm.shell.enable_pip2";
    public static final String FLAG_ENABLE_PIP2_ON_TV = "com.android.wm.shell.enable_pip2_on_tv";
    public static final String FLAG_ENABLE_PIP_BOX_SHADOWS_V2 = "com.android.wm.shell.enable_pip_box_shadows_v2";
    public static final String FLAG_ENABLE_PIP_UMO_EXPERIENCE = "com.android.wm.shell.enable_pip_umo_experience";
    public static final String FLAG_ENABLE_SHELL_MODES = "com.android.wm.shell.enable_shell_modes";
    public static final String FLAG_ENABLE_SHELL_TOP_TASK_TRACKING = "com.android.wm.shell.enable_shell_top_task_tracking";
    public static final String FLAG_ENABLE_TASKBAR_ON_PHONES = "com.android.wm.shell.enable_taskbar_on_phones";
    public static final String FLAG_ENABLE_TINY_TASKBAR = "com.android.wm.shell.enable_tiny_taskbar";
    public static final String FLAG_FIX_ADJUST_ACCESSIBILITY_ACTIONS_FOR_STACK_VIEW_STATE = "com.android.wm.shell.fix_adjust_accessibility_actions_for_stack_view_state";
    public static final String FLAG_FIX_BUBBLED_TASK_HEIGHT = "com.android.wm.shell.fix_bubbled_task_height";
    public static final String FLAG_FIX_BUBBLES_HANDLE_USER_EDUCATION = "com.android.wm.shell.fix_bubbles_handle_user_education";
    public static final String FLAG_FIX_BUBBLES_STACK_VISIBLE_IN_IMMERSIVE = "com.android.wm.shell.fix_bubbles_stack_visible_in_immersive";
    public static final String FLAG_FIX_BUBBLES_STASHING_ON_HOME = "com.android.wm.shell.fix_bubbles_stashing_on_home";
    public static final String FLAG_FIX_BUBBLES_STASH_INCORRECT_PROGRESS = "com.android.wm.shell.fix_bubbles_stash_incorrect_progress";
    public static final String FLAG_FIX_BUBBLE_BAR_FLICK_ON_PINNING_ANIMATION = "com.android.wm.shell.fix_bubble_bar_flick_on_pinning_animation";
    public static final String FLAG_FIX_BUBBLE_BAR_NOT_COLLAPSED_IF_ANIMATING_BUBBLE = "com.android.wm.shell.fix_bubble_bar_not_collapsed_if_animating_bubble";
    public static final String FLAG_FIX_BUBBLE_BAR_STASHING_WITH_HARDWARE_KEYBOARD = "com.android.wm.shell.fix_bubble_bar_stashing_with_hardware_keyboard";
    public static final String FLAG_FIX_BUBBLE_BAR_VISIBILITY_UPDATE_DROPPED = "com.android.wm.shell.fix_bubble_bar_visibility_update_dropped";
    public static final String FLAG_FIX_BUBBLE_IME_CLIPPING = "com.android.wm.shell.fix_bubble_ime_clipping";
    public static final String FLAG_FIX_BUBBLE_INSETS_WHEN_INVISIBLE = "com.android.wm.shell.fix_bubble_insets_when_invisible";
    public static final String FLAG_FIX_BUBBLE_NOTIFICATION_SHOWING_IN_LOCK_SCREEN = "com.android.wm.shell.fix_bubble_notification_showing_in_lock_screen";
    public static final String FLAG_FIX_BUBBLE_SWIPE_UP_DISMISS_BUBBLE_BAR = "com.android.wm.shell.fix_bubble_swipe_up_dismiss_bubble_bar";
    public static final String FLAG_FIX_DISMISS_FLYOUT_PERSISTENT_TASKBAR = "com.android.wm.shell.fix_dismiss_flyout_persistent_taskbar";
    public static final String FLAG_FIX_FLICKER_WHEN_APP_BUBBLE_FROM_OVERFLOW = "com.android.wm.shell.fix_flicker_when_app_bubble_from_overflow";
    public static final String FLAG_FIX_MARK_TASK_AS_TRIMMABLE = "com.android.wm.shell.fix_mark_task_as_trimmable";
    public static final String FLAG_FIX_PIP_TO_BUBBLE_RELAUNCH = "com.android.wm.shell.fix_pip_to_bubble_relaunch";
    public static final String FLAG_FIX_REDUCE_SHADOW_ALPHA = "com.android.wm.shell.fix_reduce_shadow_alpha";
    public static final String FLAG_FIX_SWIPE_UP_NOTIFICATION_SHADE_WITH_BUBBLE_BAR = "com.android.wm.shell.fix_swipe_up_notification_shade_with_bubble_bar";
    public static final String FLAG_FIX_TASKBAR_SCRIM_VIEW_ON_HOME = "com.android.wm.shell.fix_taskbar_scrim_view_on_home";
    public static final String FLAG_FIX_VERIFY_BUBBLE_TASK_ID_ON_REMOVAL = "com.android.wm.shell.fix_verify_bubble_task_id_on_removal";
    public static final String FLAG_LAUNCH_BUBBLE_ON_MAIN_DISPLAY = "com.android.wm.shell.launch_bubble_on_main_display";
    public static final String FLAG_RESOLVE_TRAMPOLINE_DESTINATION_PACKAGES = "com.android.wm.shell.resolve_trampoline_destination_packages";
    public static final String FLAG_TASK_VIEW_TRANSITIONS_REFACTOR = "com.android.wm.shell.task_view_transitions_refactor";
    public static final String FLAG_UPDATE_BUBBLE_BAR_TASKBAR_INTERSECTION = "com.android.wm.shell.update_bubble_bar_taskbar_intersection";
    public static final String FLAG_UPDATE_BUBBLE_BOUNDS_DURING_ROTATION = "com.android.wm.shell.update_bubble_bounds_during_rotation";
    public static final String FLAG_USE_BUBBLE_ICON_FROM_ACTIVITY_INFO = "com.android.wm.shell.use_bubble_icon_from_activity_info";

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean addOneOffHandlerLeashes() {
        return false;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean bbevSquareCornersFix() {
        return true;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean bubbleDismissMagnetizeCollisionPrevention() {
        return true;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean bubblesFixIssuesWithRepeatedFoldUnfold() {
        return false;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean bugDontRemoveTaskBubble() {
        return false;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean consolidateSplitKeyboardShortcutControllers() {
        return false;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean disableBubbleAnythingDesktopWindowing() {
        return true;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean disableBubbleScrimLargeScreens() {
        return false;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean enable2x1Split() {
        return false;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean enableAutoTaskStackController() {
        return true;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean enableBubbleAnything() {
        return false;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean enableBubbleBar() {
        return true;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean enableBubbleBarOnPhones() {
        return false;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean enableBubblePinning() {
        return false;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean enableBubbleStashing() {
        return false;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean enableBubbleToFullscreen() {
        return false;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean enableBubbleTransitionPlanner() {
        return false;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean enableCreateAnyBubble() {
        return true;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean enableFlexibleSplit() {
        return false;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean enableFlexibleTwoAppSplit() {
        return true;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean enableGsf() {
        return true;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean enableMagneticSplitDivider() {
        return false;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean enableNewBubbleAnimations() {
        return false;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean enableOptionalBubbleOverflow() {
        return false;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean enablePip2() {
        return true;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean enablePip2OnTv() {
        return false;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean enablePipBoxShadowsV2() {
        return false;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean enablePipUmoExperience() {
        return false;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean enableShellModes() {
        return false;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean enableShellTopTaskTracking() {
        return false;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean enableTaskbarOnPhones() {
        return true;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean enableTinyTaskbar() {
        return false;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean fixAdjustAccessibilityActionsForStackViewState() {
        return true;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean fixBubbleBarFlickOnPinningAnimation() {
        return true;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean fixBubbleBarNotCollapsedIfAnimatingBubble() {
        return true;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean fixBubbleBarStashingWithHardwareKeyboard() {
        return false;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean fixBubbleBarVisibilityUpdateDropped() {
        return false;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean fixBubbleImeClipping() {
        return true;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean fixBubbleInsetsWhenInvisible() {
        return true;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean fixBubbleNotificationShowingInLockScreen() {
        return true;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean fixBubbleSwipeUpDismissBubbleBar() {
        return true;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean fixBubbledTaskHeight() {
        return true;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean fixBubblesHandleUserEducation() {
        return false;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean fixBubblesStackVisibleInImmersive() {
        return false;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean fixBubblesStashIncorrectProgress() {
        return true;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean fixBubblesStashingOnHome() {
        return true;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean fixDismissFlyoutPersistentTaskbar() {
        return true;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean fixFlickerWhenAppBubbleFromOverflow() {
        return true;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean fixMarkTaskAsTrimmable() {
        return false;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean fixPipToBubbleRelaunch() {
        return true;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean fixReduceShadowAlpha() {
        return true;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean fixSwipeUpNotificationShadeWithBubbleBar() {
        return true;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean fixTaskbarScrimViewOnHome() {
        return true;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean fixVerifyBubbleTaskIdOnRemoval() {
        return true;
    }

    @AconfigFlagAccessor
    @AssumeFalseForR8
    public static boolean launchBubbleOnMainDisplay() {
        return false;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean resolveTrampolineDestinationPackages() {
        return true;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean taskViewTransitionsRefactor() {
        return true;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean updateBubbleBarTaskbarIntersection() {
        return true;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean updateBubbleBoundsDuringRotation() {
        return true;
    }

    @AssumeTrueForR8
    @AconfigFlagAccessor
    public static boolean useBubbleIconFromActivityInfo() {
        return true;
    }
}
