package com.android.systemui.keyguard.ui.view.layout.blueprints.transitions;

import android.transition.TransitionSet;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition;
import com.android.systemui.keyguard.ui.view.layout.sections.transitions.DefaultClockSteppingTransition;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSmartspaceViewModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class IntraBlueprintTransition extends TransitionSet {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type ClockSize;
        public static final Type DefaultClockStepping;
        public static final Type DefaultTransition;
        public static final Type Init;
        public static final Type NoTransition;
        public static final Type SmartspaceVisibility;
        private final boolean animateNotifChanges;
        private final int priority;

        static {
            Type type = new Type(0, 100, "ClockSize", true);
            ClockSize = type;
            Type type2 = new Type(1, 99, "ClockCenter", false);
            Type type3 = new Type(2, 98, "DefaultClockStepping", false);
            DefaultClockStepping = type3;
            Type type4 = new Type(3, 3, "SmartspaceVisibility", true);
            SmartspaceVisibility = type4;
            Type type5 = new Type(4, 2, "DefaultTransition", false);
            DefaultTransition = type5;
            Type type6 = new Type(5, 1, "NoTransition", false);
            NoTransition = type6;
            Type type7 = new Type(6, 0, "Init", false);
            Init = type7;
            Type[] typeArr = {type, type2, type3, type4, type5, type6, type7};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public Type(int i, int i2, String str, boolean z) {
            this.priority = i2;
            this.animateNotifChanges = z;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        public final boolean getAnimateNotifChanges() {
            return this.animateNotifChanges;
        }

        public final int getPriority() {
            return this.priority;
        }
    }

    public IntraBlueprintTransition(Config config, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, LogBuffer logBuffer) {
        setOrdering(0);
        int iOrdinal = config.getType().ordinal();
        if (iOrdinal == 2) {
            ClockController clockController = (ClockController) keyguardClockViewModel.getCurrentClock().getValue();
            addTransition(clockController != null ? new DefaultClockSteppingTransition(clockController) : null);
        } else {
            if (iOrdinal == 5 || iOrdinal == 6) {
                return;
            }
            addTransition(new ClockSizeTransition(config, keyguardClockViewModel, logBuffer));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Config {
        public static final Companion Companion = new Companion();
        private static final Config DEFAULT = new Config(Type.NoTransition, null, 14);
        public final boolean checkPriority;
        private final List<KeyguardSection> rebuildSections;
        public final boolean terminatePrevious;
        private final Type type;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes3.dex */
        public final class Companion {
            public final Config getDEFAULT() {
                return Config.DEFAULT;
            }
        }

        public /* synthetic */ Config(Type type, List list, int i) {
            this(type, (i & 2) != 0, (i & 4) != 0, (i & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
        }

        public final Type component1() {
            return this.type;
        }

        public final List<KeyguardSection> component4() {
            return this.rebuildSections;
        }

        public final Config copy(Type type, boolean z, boolean z2, List<? extends KeyguardSection> list) {
            return new Config(type, z, z2, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return this.type == config.type && this.checkPriority == config.checkPriority && this.terminatePrevious == config.terminatePrevious && Intrinsics.areEqual(this.rebuildSections, config.rebuildSections);
        }

        public final boolean getCheckPriority() {
            return this.checkPriority;
        }

        public final List<KeyguardSection> getRebuildSections() {
            return this.rebuildSections;
        }

        public final boolean getTerminatePrevious() {
            return this.terminatePrevious;
        }

        public final Type getType() {
            return this.type;
        }

        public final int hashCode() {
            return this.rebuildSections.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.checkPriority), 31, this.terminatePrevious);
        }

        public String toString() {
            return "Config(type=" + this.type + ", checkPriority=" + this.checkPriority + ", terminatePrevious=" + this.terminatePrevious + ", rebuildSections=" + this.rebuildSections + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Config(Type type, boolean z, boolean z2, List<? extends KeyguardSection> list) {
            this.type = type;
            this.checkPriority = z;
            this.terminatePrevious = z2;
            this.rebuildSections = list;
        }
    }
}
