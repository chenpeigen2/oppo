package com.android.systemui.keyguard.shared.model;

import androidx.fragment.app.Fragment$$ExternalSyntheticBUOutline0;
import com.android.compose.animation.scene.ContentKey;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KeyguardState[] $VALUES;
    public static final KeyguardState ALTERNATE_BOUNCER;
    public static final KeyguardState AOD;
    public static final Companion Companion;
    public static final KeyguardState DOZING;
    public static final KeyguardState DREAMING;
    public static final KeyguardState GLANCEABLE_HUB;
    public static final KeyguardState GONE;
    public static final KeyguardState LOCKSCREEN;
    public static final KeyguardState OCCLUDED;
    public static final KeyguardState OFF;
    public static final KeyguardState PRIMARY_BOUNCER;
    public static final KeyguardState UNDEFINED;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean deviceIsAsleepInState(KeyguardState keyguardState, ContentKey contentKey) {
            return !deviceIsAwakeInState(keyguardState, contentKey);
        }

        public final boolean deviceIsAwakeInState(KeyguardState keyguardState, ContentKey contentKey) {
            keyguardState.checkValidState();
            switch (keyguardState.ordinal()) {
                case 0:
                case 1:
                case 2:
                case 3:
                    return false;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    return true;
                case 9:
                    contentKey.getClass();
                    return !Intrinsics.areEqual(contentKey, Scenes.Dream);
                case 10:
                    return true;
                default:
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return false;
            }
        }
    }

    static {
        KeyguardState keyguardState = new KeyguardState("OFF", 0);
        OFF = keyguardState;
        KeyguardState keyguardState2 = new KeyguardState("DOZING", 1);
        DOZING = keyguardState2;
        KeyguardState keyguardState3 = new KeyguardState("DREAMING", 2);
        DREAMING = keyguardState3;
        KeyguardState keyguardState4 = new KeyguardState("AOD", 3);
        AOD = keyguardState4;
        KeyguardState keyguardState5 = new KeyguardState("ALTERNATE_BOUNCER", 4);
        ALTERNATE_BOUNCER = keyguardState5;
        KeyguardState keyguardState6 = new KeyguardState("PRIMARY_BOUNCER", 5);
        PRIMARY_BOUNCER = keyguardState6;
        KeyguardState keyguardState7 = new KeyguardState("LOCKSCREEN", 6);
        LOCKSCREEN = keyguardState7;
        KeyguardState keyguardState8 = new KeyguardState("GLANCEABLE_HUB", 7);
        GLANCEABLE_HUB = keyguardState8;
        KeyguardState keyguardState9 = new KeyguardState("GONE", 8);
        GONE = keyguardState9;
        KeyguardState keyguardState10 = new KeyguardState("UNDEFINED", 9);
        UNDEFINED = keyguardState10;
        KeyguardState keyguardState11 = new KeyguardState("OCCLUDED", 10);
        OCCLUDED = keyguardState11;
        KeyguardState[] keyguardStateArr = {keyguardState, keyguardState2, keyguardState3, keyguardState4, keyguardState5, keyguardState6, keyguardState7, keyguardState8, keyguardState9, keyguardState10, keyguardState11};
        $VALUES = keyguardStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(keyguardStateArr);
        Companion = new Companion();
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static KeyguardState valueOf(String str) {
        return (KeyguardState) Enum.valueOf(KeyguardState.class, str);
    }

    public static KeyguardState[] values() {
        return (KeyguardState[]) $VALUES.clone();
    }

    public final void checkValidState() {
        if (this != UNDEFINED) {
            return;
        }
        Fragment$$ExternalSyntheticBUOutline0.m("State ", this, " is not a valid state when scene container is disabled");
    }

    public final ContentKey mapToSceneContainerContent() {
        switch (ordinal()) {
            case 0:
            case 1:
            case 3:
            case 4:
            case 6:
                return Scenes.Lockscreen;
            case 2:
                return Scenes.Dream;
            case 5:
                return Overlays.Bouncer;
            case 7:
                return Scenes.Communal;
            case 8:
                return Scenes.Gone;
            case 9:
                return null;
            case 10:
                return Scenes.Occluded;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
        }
    }

    public final KeyguardState mapToSceneContainerState() {
        switch (ordinal()) {
            case 0:
            case 1:
            case 3:
            case 4:
            case 6:
                return this;
            case 2:
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return UNDEFINED;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
        }
    }
}
