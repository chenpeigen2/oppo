package com.android.wm.shell.windowdecor;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Binder;
import android.view.InsetsBoundingRect;
import android.view.WindowInsets;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WindowDecorationInsets {
    public static final Companion Companion = new Companion(null);
    private static final int INDEX = 0;
    private static final String TAG = "WindowDecorationInsets";
    private final AppBoundsExclusion appBoundsExclusion;
    private final List<Rect> boundingRects;
    private final int flags;
    private final Frame frame;
    private final List<InsetsBoundingRect> insetsBoundingRects;
    private final Binder owner;
    private final boolean shouldAddCaptionInset;
    private final WindowContainerToken token;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class AppBoundsExclusion {
        private final Rect taskFrame;

        public AppBoundsExclusion(Rect rect) {
            this.taskFrame = rect;
        }

        public static /* synthetic */ AppBoundsExclusion copy$default(AppBoundsExclusion appBoundsExclusion, Rect rect, int i, Object obj) {
            if ((i & 1) != 0) {
                rect = appBoundsExclusion.taskFrame;
            }
            return appBoundsExclusion.copy(rect);
        }

        public final Rect component1() {
            return this.taskFrame;
        }

        public final AppBoundsExclusion copy(Rect rect) {
            return new AppBoundsExclusion(rect);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AppBoundsExclusion) && Intrinsics.areEqual(this.taskFrame, ((AppBoundsExclusion) obj).taskFrame);
        }

        public final Rect getTaskFrame() {
            return this.taskFrame;
        }

        public int hashCode() {
            return this.taskFrame.hashCode();
        }

        public String toString() {
            return "AppBoundsExclusion(taskFrame=" + this.taskFrame + ")";
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ WindowDecorationInsets(android.window.WindowContainerToken r13, android.os.Binder r14, android.graphics.Rect r15, android.graphics.Rect r16, java.util.List r17, java.util.List r18, int r19, boolean r20, boolean r21, int r22, kotlin.jvm.internal.DefaultConstructorMarker r23) {
        /*
            r12 = this;
            r0 = r22
            r1 = r0 & 8
            if (r1 == 0) goto L9
            r1 = 0
            r6 = r1
            goto Lb
        L9:
            r6 = r16
        Lb:
            r1 = r0 & 16
            if (r1 == 0) goto L15
            java.util.List r1 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            r7 = r1
            goto L17
        L15:
            r7 = r17
        L17:
            r1 = r0 & 32
            if (r1 == 0) goto L21
            java.util.List r1 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            r8 = r1
            goto L23
        L21:
            r8 = r18
        L23:
            r1 = r0 & 64
            r2 = 0
            if (r1 == 0) goto L2a
            r9 = r2
            goto L2c
        L2a:
            r9 = r19
        L2c:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L32
            r10 = r2
            goto L34
        L32:
            r10 = r20
        L34:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L3e
            r11 = r2
            r3 = r13
            r4 = r14
            r5 = r15
            r2 = r12
            goto L44
        L3e:
            r11 = r21
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
        L44:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.WindowDecorationInsets.<init>(android.window.WindowContainerToken, android.os.Binder, android.graphics.Rect, android.graphics.Rect, java.util.List, java.util.List, int, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    private final WindowContainerToken component1() {
        return this.token;
    }

    private final Binder component2() {
        return this.owner;
    }

    private final Frame component3() {
        return this.frame;
    }

    private final List<Rect> component4() {
        return this.boundingRects;
    }

    private final List<InsetsBoundingRect> component5() {
        return this.insetsBoundingRects;
    }

    private final int component6() {
        return this.flags;
    }

    private final boolean component7() {
        return this.shouldAddCaptionInset;
    }

    private final AppBoundsExclusion component8() {
        return this.appBoundsExclusion;
    }

    private final WindowDecorationInsets copy(WindowContainerToken windowContainerToken, Binder binder, Frame frame, List<Rect> list, List<? extends InsetsBoundingRect> list2, int i, boolean z, AppBoundsExclusion appBoundsExclusion) {
        return new WindowDecorationInsets(windowContainerToken, binder, frame, list, list2, i, z, appBoundsExclusion);
    }

    public static /* synthetic */ WindowDecorationInsets copy$default(WindowDecorationInsets windowDecorationInsets, WindowContainerToken windowContainerToken, Binder binder, Frame frame, List list, List list2, int i, boolean z, AppBoundsExclusion appBoundsExclusion, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            windowContainerToken = windowDecorationInsets.token;
        }
        if ((i2 & 2) != 0) {
            binder = windowDecorationInsets.owner;
        }
        if ((i2 & 4) != 0) {
            frame = windowDecorationInsets.frame;
        }
        if ((i2 & 8) != 0) {
            list = windowDecorationInsets.boundingRects;
        }
        if ((i2 & 16) != 0) {
            list2 = windowDecorationInsets.insetsBoundingRects;
        }
        if ((i2 & 32) != 0) {
            i = windowDecorationInsets.flags;
        }
        if ((i2 & 64) != 0) {
            z = windowDecorationInsets.shouldAddCaptionInset;
        }
        if ((i2 & 128) != 0) {
            appBoundsExclusion = windowDecorationInsets.appBoundsExclusion;
        }
        boolean z2 = z;
        AppBoundsExclusion appBoundsExclusion2 = appBoundsExclusion;
        List list3 = list2;
        int i3 = i;
        return windowDecorationInsets.copy(windowContainerToken, binder, frame, list, list3, i3, z2, appBoundsExclusion2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowDecorationInsets)) {
            return false;
        }
        WindowDecorationInsets windowDecorationInsets = (WindowDecorationInsets) obj;
        return Intrinsics.areEqual(this.token, windowDecorationInsets.token) && Intrinsics.areEqual(this.owner, windowDecorationInsets.owner) && Intrinsics.areEqual(this.frame, windowDecorationInsets.frame) && Intrinsics.areEqual(this.boundingRects, windowDecorationInsets.boundingRects) && Intrinsics.areEqual(this.insetsBoundingRects, windowDecorationInsets.insetsBoundingRects) && this.flags == windowDecorationInsets.flags && this.shouldAddCaptionInset == windowDecorationInsets.shouldAddCaptionInset && Intrinsics.areEqual(this.appBoundsExclusion, windowDecorationInsets.appBoundsExclusion);
    }

    public int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.flags, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.frame.hashCode() + ((this.owner.hashCode() + (this.token.hashCode() * 31)) * 31)) * 31, 31, this.boundingRects), 31, this.insetsBoundingRects), 31), 31, this.shouldAddCaptionInset);
        AppBoundsExclusion appBoundsExclusion = this.appBoundsExclusion;
        return iM + (appBoundsExclusion == null ? 0 : appBoundsExclusion.hashCode());
    }

    public final void remove(WindowContainerTransaction windowContainerTransaction) {
        windowContainerTransaction.removeInsetsSource(this.token, this.owner, 0, WindowInsets.Type.captionBar());
        windowContainerTransaction.removeInsetsSource(this.token, this.owner, 0, WindowInsets.Type.mandatorySystemGestures());
    }

    public String toString() {
        return "WindowDecorationInsets(token=" + this.token + ", owner=" + this.owner + ", frame=" + this.frame + ", boundingRects=" + this.boundingRects + ", insetsBoundingRects=" + this.insetsBoundingRects + ", flags=" + this.flags + ", shouldAddCaptionInset=" + this.shouldAddCaptionInset + ", appBoundsExclusion=" + this.appBoundsExclusion + ")";
    }

    public final void update(WindowContainerTransaction windowContainerTransaction) {
        if (this.shouldAddCaptionInset) {
            WdLog.logD(TAG, "update insets for wc=%s with frame=%s, rects=%s, appBoundsExclusion=%s", this.token, this.frame, this.boundingRects, this.appBoundsExclusion);
            Rect[] rectArr = this.boundingRects.isEmpty() ? null : (Rect[]) this.boundingRects.toArray(new Rect[0]);
            Frame frame = this.frame;
            if (frame instanceof Frame.Absolute) {
                windowContainerTransaction.addInsetsSource(this.token, this.owner, 0, WindowInsets.Type.captionBar(), ((Frame.Absolute) this.frame).getRect(), rectArr, this.flags);
                windowContainerTransaction.addInsetsSource(this.token, this.owner, 0, WindowInsets.Type.mandatorySystemGestures(), ((Frame.Absolute) this.frame).getRect(), rectArr, 0);
            } else {
                if (!(frame instanceof Frame.Relative)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                Insets insetsOf = Insets.of(0, ((Frame.Relative) frame).getHeight(), 0, 0);
                windowContainerTransaction.addInsetsSource(this.token, this.owner, 0, WindowInsets.Type.captionBar(), insetsOf, rectArr, this.flags);
                windowContainerTransaction.addInsetsSource(this.token, this.owner, 0, WindowInsets.Type.mandatorySystemGestures(), insetsOf, rectArr, 0);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    abstract class Frame {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Relative extends Frame {
            private final int height;

            public Relative(int i) {
                super(null);
                this.height = i;
            }

            public static /* synthetic */ Relative copy$default(Relative relative, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = relative.height;
                }
                return relative.copy(i);
            }

            public final int component1() {
                return this.height;
            }

            public final Relative copy(int i) {
                return new Relative(i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Relative) && this.height == ((Relative) obj).height;
            }

            @Override // com.android.wm.shell.windowdecor.WindowDecorationInsets.Frame
            public int getHeight() {
                return this.height;
            }

            public int hashCode() {
                return Integer.hashCode(this.height);
            }

            public String toString() {
                return ActionsConstraints$$ExternalSyntheticOutline0.m(this.height, "Relative(height=", ")");
            }
        }

        public /* synthetic */ Frame(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract int getHeight();

        private Frame() {
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Absolute extends Frame {
            private final int height;
            private final Rect rect;

            public /* synthetic */ Absolute(Rect rect, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(rect, (i2 & 2) != 0 ? rect.height() : i);
            }

            public static /* synthetic */ Absolute copy$default(Absolute absolute, Rect rect, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    rect = absolute.rect;
                }
                if ((i2 & 2) != 0) {
                    i = absolute.height;
                }
                return absolute.copy(rect, i);
            }

            public final Rect component1() {
                return this.rect;
            }

            public final int component2() {
                return this.height;
            }

            public final Absolute copy(Rect rect, int i) {
                return new Absolute(rect, i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Absolute)) {
                    return false;
                }
                Absolute absolute = (Absolute) obj;
                return Intrinsics.areEqual(this.rect, absolute.rect) && this.height == absolute.height;
            }

            @Override // com.android.wm.shell.windowdecor.WindowDecorationInsets.Frame
            public int getHeight() {
                return this.height;
            }

            public final Rect getRect() {
                return this.rect;
            }

            public int hashCode() {
                return Integer.hashCode(this.height) + (this.rect.hashCode() * 31);
            }

            public String toString() {
                return "Absolute(rect=" + this.rect + ", height=" + this.height + ")";
            }

            public Absolute(Rect rect, int i) {
                super(null);
                this.rect = rect;
                this.height = i;
            }
        }
    }

    public /* synthetic */ WindowDecorationInsets(WindowContainerToken windowContainerToken, Binder binder, Frame frame, List list, List list2, int i, boolean z, AppBoundsExclusion appBoundsExclusion, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(windowContainerToken, binder, frame, (i2 & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i2 & 16) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? null : appBoundsExclusion);
    }

    private WindowDecorationInsets(WindowContainerToken windowContainerToken, Binder binder, Frame frame, List<Rect> list, List<? extends InsetsBoundingRect> list2, int i, boolean z, AppBoundsExclusion appBoundsExclusion) {
        this.token = windowContainerToken;
        this.owner = binder;
        this.frame = frame;
        this.boundingRects = list;
        this.insetsBoundingRects = list2;
        this.flags = i;
        this.shouldAddCaptionInset = z;
        this.appBoundsExclusion = appBoundsExclusion;
    }

    public WindowDecorationInsets(WindowContainerToken windowContainerToken, Binder binder, Rect rect, Rect rect2, List<Rect> list, List<? extends InsetsBoundingRect> list2, int i, boolean z, boolean z2) {
        List<Rect> list3;
        List<? extends InsetsBoundingRect> list4;
        int i2;
        boolean z3;
        AppBoundsExclusion appBoundsExclusion;
        Frame.Relative relative = new Frame.Relative(rect.height());
        if (!z2) {
            list3 = list;
            list4 = list2;
            i2 = i;
            z3 = z;
            appBoundsExclusion = null;
        } else {
            if (rect2 == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
                throw null;
            }
            AppBoundsExclusion appBoundsExclusion2 = new AppBoundsExclusion(rect2);
            list3 = list;
            list4 = list2;
            i2 = i;
            z3 = z;
            appBoundsExclusion = appBoundsExclusion2;
        }
        this(windowContainerToken, binder, relative, list3, list4, i2, z3, appBoundsExclusion);
    }
}
