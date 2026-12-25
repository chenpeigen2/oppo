package com.android.systemui.controls.dagger;

import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.ControlsTileResourceConfiguration;
import com.android.systemui.controls.controller.ControlsTileResourceConfigurationImpl;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.settings.ControlsSettingsRepository;
import com.android.systemui.controls.ui.ControlsUiController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import dagger.Lazy;
import java.util.Optional;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ControlsComponent {
    private final StateFlow canShowWhileLockedSetting;
    private final Optional<ControlsController> controlsController;
    private final Optional<ControlsListingController> controlsListingController;
    private final ControlsTileResourceConfiguration controlsTileResourceConfiguration;
    private final Optional<ControlsUiController> controlsUiController;
    public final boolean featureEnabled;
    private final KeyguardStateController keyguardStateController;
    private final LockPatternUtils lockPatternUtils;
    private final UserTracker userTracker;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Visibility {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Visibility[] $VALUES;
        public static final Visibility AVAILABLE;
        public static final Visibility AVAILABLE_AFTER_UNLOCK;
        public static final Visibility UNAVAILABLE;

        static {
            Visibility visibility = new Visibility("AVAILABLE", 0);
            AVAILABLE = visibility;
            Visibility visibility2 = new Visibility("AVAILABLE_AFTER_UNLOCK", 1);
            AVAILABLE_AFTER_UNLOCK = visibility2;
            Visibility visibility3 = new Visibility("UNAVAILABLE", 2);
            UNAVAILABLE = visibility3;
            Visibility[] visibilityArr = {visibility, visibility2, visibility3};
            $VALUES = visibilityArr;
            $ENTRIES = EnumEntriesKt.enumEntries(visibilityArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Visibility valueOf(String str) {
            return (Visibility) Enum.valueOf(Visibility.class, str);
        }

        public static Visibility[] values() {
            return (Visibility[]) $VALUES.clone();
        }
    }

    public ControlsComponent(boolean z, Lazy lazy, Lazy lazy2, Lazy lazy3, LockPatternUtils lockPatternUtils, KeyguardStateController keyguardStateController, UserTracker userTracker, ControlsSettingsRepository controlsSettingsRepository, Optional<ControlsTileResourceConfiguration> optional) {
        this.featureEnabled = z;
        this.lockPatternUtils = lockPatternUtils;
        this.keyguardStateController = keyguardStateController;
        this.userTracker = userTracker;
        this.controlsController = optionalIf(z, lazy);
        this.controlsUiController = optionalIf(z, lazy2);
        this.controlsListingController = optionalIf(z, lazy3);
        this.canShowWhileLockedSetting = controlsSettingsRepository.getCanShowControlsInLockscreen();
        this.controlsTileResourceConfiguration = optional.orElse(new ControlsTileResourceConfigurationImpl());
    }

    public static Optional optionalIf(boolean z, Lazy lazy) {
        if (z) {
            Optional optionalOf = Optional.of(lazy.get());
            optionalOf.getClass();
            return optionalOf;
        }
        Optional optionalEmpty = Optional.empty();
        optionalEmpty.getClass();
        return optionalEmpty;
    }

    public final StateFlow getCanShowWhileLockedSetting() {
        return this.canShowWhileLockedSetting;
    }

    public final Optional<ControlsController> getControlsController() {
        return this.controlsController;
    }

    public final Optional<ControlsListingController> getControlsListingController() {
        return this.controlsListingController;
    }

    public final Optional<ControlsUiController> getControlsUiController() {
        return this.controlsUiController;
    }

    public final String getPackageName() {
        return this.controlsTileResourceConfiguration.getPackageName();
    }

    public final int getTileImageId() {
        return this.controlsTileResourceConfiguration.getTileImageId();
    }

    public final int getTileTitleId() {
        return this.controlsTileResourceConfiguration.getTileTitleId();
    }

    public final Visibility getVisibility() {
        return !this.featureEnabled ? Visibility.UNAVAILABLE : this.lockPatternUtils.getStrongAuthForUser(this.userTracker.getUserHandle().getIdentifier()) == 1 ? Visibility.AVAILABLE_AFTER_UNLOCK : (((Boolean) this.canShowWhileLockedSetting.getValue()).booleanValue() || this.keyguardStateController.isUnlocked()) ? Visibility.AVAILABLE : Visibility.AVAILABLE_AFTER_UNLOCK;
    }
}
