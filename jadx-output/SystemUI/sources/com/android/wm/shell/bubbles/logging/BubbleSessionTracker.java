package com.android.wm.shell.bubbles.logging;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleOverflow;
import com.android.wm.shell.bubbles.BubbleViewProvider;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface BubbleSessionTracker {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final String getBubblePackageForLogging(BubbleViewProvider bubbleViewProvider) {
            String packageName;
            if (bubbleViewProvider instanceof Bubble) {
                packageName = ((Bubble) bubbleViewProvider).getPackageName();
            } else if (bubbleViewProvider instanceof BubbleOverflow) {
                packageName = BubbleOverflow.KEY;
            } else if (bubbleViewProvider == null) {
                BubbleLog.w$default("BubbleSessionTracker.getBubblePackageForLogging: null BubbleViewProvider", null, null, 6, null);
                packageName = "null";
            } else {
                BubbleLog.w$default("BubbleSessionTracker.getBubblePackageForLogging: Unsupported type of BubbleViewProvider with key %s", new Object[]{bubbleViewProvider.getKey()}, null, 4, null);
                packageName = "unknown";
            }
            packageName.getClass();
            return packageName;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public abstract class SessionEvent {
        public /* synthetic */ SessionEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Ended extends SessionEvent {
            public static final Companion Companion = new Companion(null);
            private final boolean forBubbleBar;

            public Ended(boolean z) {
                super(null);
                this.forBubbleBar = z;
            }

            public static /* synthetic */ Ended copy$default(Ended ended, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = ended.forBubbleBar;
                }
                return ended.copy(z);
            }

            public static final Ended forBubbleBar() {
                return Companion.forBubbleBar();
            }

            public static final Ended forFloatingBubble() {
                return Companion.forFloatingBubble();
            }

            public final boolean component1() {
                return this.forBubbleBar;
            }

            public final Ended copy(boolean z) {
                return new Ended(z);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Ended) && this.forBubbleBar == ((Ended) obj).forBubbleBar;
            }

            public final boolean getForBubbleBar() {
                return this.forBubbleBar;
            }

            public int hashCode() {
                return Boolean.hashCode(this.forBubbleBar);
            }

            public String toString() {
                return OplusLockIconView$$ExternalSyntheticOutline0.m("Ended(forBubbleBar=", ")", this.forBubbleBar);
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final Ended forBubbleBar() {
                    return new Ended(true);
                }

                public final Ended forFloatingBubble() {
                    return new Ended(false);
                }

                private Companion() {
                }
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Started extends SessionEvent {
            public static final Companion Companion = new Companion(null);
            private final boolean forBubbleBar;
            private final String selectedBubblePackage;

            public Started(boolean z, String str) {
                super(null);
                this.forBubbleBar = z;
                this.selectedBubblePackage = str;
            }

            public static /* synthetic */ Started copy$default(Started started, boolean z, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = started.forBubbleBar;
                }
                if ((i & 2) != 0) {
                    str = started.selectedBubblePackage;
                }
                return started.copy(z, str);
            }

            public static final Started forBubbleBar(String str) {
                return Companion.forBubbleBar(str);
            }

            public static final Started forFloatingBubble(String str) {
                return Companion.forFloatingBubble(str);
            }

            public final boolean component1() {
                return this.forBubbleBar;
            }

            public final String component2() {
                return this.selectedBubblePackage;
            }

            public final Started copy(boolean z, String str) {
                return new Started(z, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Started)) {
                    return false;
                }
                Started started = (Started) obj;
                return this.forBubbleBar == started.forBubbleBar && Intrinsics.areEqual(this.selectedBubblePackage, started.selectedBubblePackage);
            }

            public final boolean getForBubbleBar() {
                return this.forBubbleBar;
            }

            public final String getSelectedBubblePackage() {
                return this.selectedBubblePackage;
            }

            public int hashCode() {
                return this.selectedBubblePackage.hashCode() + (Boolean.hashCode(this.forBubbleBar) * 31);
            }

            public String toString() {
                return "Started(forBubbleBar=" + this.forBubbleBar + ", selectedBubblePackage=" + this.selectedBubblePackage + ")";
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final Started forBubbleBar(String str) {
                    return new Started(true, str);
                }

                public final Started forFloatingBubble(String str) {
                    return new Started(false, str);
                }

                private Companion() {
                }
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class SwitchedBubble extends SessionEvent {
            public static final Companion Companion = new Companion(null);
            private final boolean forBubbleBar;
            private final String toBubblePackage;

            public SwitchedBubble(boolean z, String str) {
                super(null);
                this.forBubbleBar = z;
                this.toBubblePackage = str;
            }

            public static /* synthetic */ SwitchedBubble copy$default(SwitchedBubble switchedBubble, boolean z, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = switchedBubble.forBubbleBar;
                }
                if ((i & 2) != 0) {
                    str = switchedBubble.toBubblePackage;
                }
                return switchedBubble.copy(z, str);
            }

            public static final SwitchedBubble forBubbleBar(String str) {
                return Companion.forBubbleBar(str);
            }

            public static final SwitchedBubble forFloatingBubble(String str) {
                return Companion.forFloatingBubble(str);
            }

            public final boolean component1() {
                return this.forBubbleBar;
            }

            public final String component2() {
                return this.toBubblePackage;
            }

            public final SwitchedBubble copy(boolean z, String str) {
                return new SwitchedBubble(z, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SwitchedBubble)) {
                    return false;
                }
                SwitchedBubble switchedBubble = (SwitchedBubble) obj;
                return this.forBubbleBar == switchedBubble.forBubbleBar && Intrinsics.areEqual(this.toBubblePackage, switchedBubble.toBubblePackage);
            }

            public final boolean getForBubbleBar() {
                return this.forBubbleBar;
            }

            public final String getToBubblePackage() {
                return this.toBubblePackage;
            }

            public int hashCode() {
                return this.toBubblePackage.hashCode() + (Boolean.hashCode(this.forBubbleBar) * 31);
            }

            public String toString() {
                return "SwitchedBubble(forBubbleBar=" + this.forBubbleBar + ", toBubblePackage=" + this.toBubblePackage + ")";
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final SwitchedBubble forBubbleBar(String str) {
                    return new SwitchedBubble(true, str);
                }

                public final SwitchedBubble forFloatingBubble(String str) {
                    return new SwitchedBubble(false, str);
                }

                private Companion() {
                }
            }
        }

        private SessionEvent() {
        }
    }

    static String getBubblePackageForLogging(BubbleViewProvider bubbleViewProvider) {
        return Companion.getBubblePackageForLogging(bubbleViewProvider);
    }

    void log(SessionEvent sessionEvent);
}
