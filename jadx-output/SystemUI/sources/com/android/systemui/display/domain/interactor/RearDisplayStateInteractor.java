package com.android.systemui.display.domain.interactor;

import android.view.Display;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface RearDisplayStateInteractor {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class State {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Disabled extends State {
            public static final Disabled INSTANCE = new Disabled();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Disabled);
            }

            public final int hashCode() {
                return 1381614725;
            }

            public String toString() {
                return "Disabled";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Enabled extends State {
            private final Display innerDisplay;

            public Enabled(Display display) {
                this.innerDisplay = display;
            }

            public final Display component1() {
                return this.innerDisplay;
            }

            public final Enabled copy(Display display) {
                return new Enabled(display);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Enabled) && Intrinsics.areEqual(this.innerDisplay, ((Enabled) obj).innerDisplay);
            }

            public final Display getInnerDisplay() {
                return this.innerDisplay;
            }

            public final int hashCode() {
                return this.innerDisplay.hashCode();
            }

            public String toString() {
                return "Enabled(innerDisplay=" + this.innerDisplay + ")";
            }
        }
    }

    Flow getState();
}
