package com.android.wm.shell.compatui.letterbox.lifecycle;

import android.graphics.Rect;
import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.window.embedding.EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LetterboxLifecycleEvent {
    private final SurfaceControl activityLeash;
    private final WindowContainerToken containerToken;
    private final int displayId;
    private final boolean isBubble;
    private final boolean isTranslucent;
    private final Rect letterboxBounds;
    private final boolean mainWindowHasRoundedCorners;
    private final boolean supportsInput;
    private final Rect taskBounds;
    private final int taskId;
    private final SurfaceControl taskLeash;
    private final LetterboxLifecycleEventType type;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ LetterboxLifecycleEvent(com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventType r2, int r3, int r4, android.graphics.Rect r5, android.graphics.Rect r6, android.window.WindowContainerToken r7, android.view.SurfaceControl r8, android.view.SurfaceControl r9, boolean r10, boolean r11, boolean r12, boolean r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
        /*
            r1 = this;
            r15 = r14 & 1
            if (r15 == 0) goto L6
            com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventType r2 = com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventType.NONE
        L6:
            r15 = r14 & 2
            r0 = -1
            if (r15 == 0) goto Lc
            r3 = r0
        Lc:
            r15 = r14 & 4
            if (r15 == 0) goto L11
            r4 = r0
        L11:
            r15 = r14 & 16
            r0 = 0
            if (r15 == 0) goto L17
            r6 = r0
        L17:
            r15 = r14 & 32
            if (r15 == 0) goto L1c
            r7 = r0
        L1c:
            r15 = r14 & 64
            if (r15 == 0) goto L21
            r8 = r0
        L21:
            r15 = r14 & 128(0x80, float:1.8E-43)
            if (r15 == 0) goto L26
            r9 = r0
        L26:
            r15 = r14 & 256(0x100, float:3.59E-43)
            r0 = 0
            if (r15 == 0) goto L2c
            r10 = r0
        L2c:
            r15 = r14 & 512(0x200, float:7.17E-43)
            if (r15 == 0) goto L31
            r11 = r0
        L31:
            r15 = r14 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L36
            r12 = 1
        L36:
            r14 = r14 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L48
            r15 = r0
            r13 = r11
            r14 = r12
            r11 = r9
            r12 = r10
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L55
        L48:
            r15 = r13
            r14 = r12
            r12 = r10
            r13 = r11
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L55:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEvent.<init>(com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventType, int, int, android.graphics.Rect, android.graphics.Rect, android.window.WindowContainerToken, android.view.SurfaceControl, android.view.SurfaceControl, boolean, boolean, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public static /* synthetic */ LetterboxLifecycleEvent copy$default(LetterboxLifecycleEvent letterboxLifecycleEvent, LetterboxLifecycleEventType letterboxLifecycleEventType, int i, int i2, Rect rect, Rect rect2, WindowContainerToken windowContainerToken, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, boolean z, boolean z2, boolean z3, boolean z4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            letterboxLifecycleEventType = letterboxLifecycleEvent.type;
        }
        if ((i3 & 2) != 0) {
            i = letterboxLifecycleEvent.taskId;
        }
        if ((i3 & 4) != 0) {
            i2 = letterboxLifecycleEvent.displayId;
        }
        if ((i3 & 8) != 0) {
            rect = letterboxLifecycleEvent.taskBounds;
        }
        if ((i3 & 16) != 0) {
            rect2 = letterboxLifecycleEvent.letterboxBounds;
        }
        if ((i3 & 32) != 0) {
            windowContainerToken = letterboxLifecycleEvent.containerToken;
        }
        if ((i3 & 64) != 0) {
            surfaceControl = letterboxLifecycleEvent.taskLeash;
        }
        if ((i3 & 128) != 0) {
            surfaceControl2 = letterboxLifecycleEvent.activityLeash;
        }
        if ((i3 & 256) != 0) {
            z = letterboxLifecycleEvent.isBubble;
        }
        if ((i3 & 512) != 0) {
            z2 = letterboxLifecycleEvent.isTranslucent;
        }
        if ((i3 & 1024) != 0) {
            z3 = letterboxLifecycleEvent.supportsInput;
        }
        if ((i3 & 2048) != 0) {
            z4 = letterboxLifecycleEvent.mainWindowHasRoundedCorners;
        }
        boolean z5 = z3;
        boolean z6 = z4;
        boolean z7 = z;
        boolean z8 = z2;
        SurfaceControl surfaceControl3 = surfaceControl;
        SurfaceControl surfaceControl4 = surfaceControl2;
        Rect rect3 = rect2;
        WindowContainerToken windowContainerToken2 = windowContainerToken;
        return letterboxLifecycleEvent.copy(letterboxLifecycleEventType, i, i2, rect, rect3, windowContainerToken2, surfaceControl3, surfaceControl4, z7, z8, z5, z6);
    }

    public final LetterboxLifecycleEventType component1() {
        return this.type;
    }

    public final boolean component10() {
        return this.isTranslucent;
    }

    public final boolean component11() {
        return this.supportsInput;
    }

    public final boolean component12() {
        return this.mainWindowHasRoundedCorners;
    }

    public final int component2() {
        return this.taskId;
    }

    public final int component3() {
        return this.displayId;
    }

    public final Rect component4() {
        return this.taskBounds;
    }

    public final Rect component5() {
        return this.letterboxBounds;
    }

    public final WindowContainerToken component6() {
        return this.containerToken;
    }

    public final SurfaceControl component7() {
        return this.taskLeash;
    }

    public final SurfaceControl component8() {
        return this.activityLeash;
    }

    public final boolean component9() {
        return this.isBubble;
    }

    public final LetterboxLifecycleEvent copy(LetterboxLifecycleEventType letterboxLifecycleEventType, int i, int i2, Rect rect, Rect rect2, WindowContainerToken windowContainerToken, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, boolean z, boolean z2, boolean z3, boolean z4) {
        return new LetterboxLifecycleEvent(letterboxLifecycleEventType, i, i2, rect, rect2, windowContainerToken, surfaceControl, surfaceControl2, z, z2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LetterboxLifecycleEvent)) {
            return false;
        }
        LetterboxLifecycleEvent letterboxLifecycleEvent = (LetterboxLifecycleEvent) obj;
        return this.type == letterboxLifecycleEvent.type && this.taskId == letterboxLifecycleEvent.taskId && this.displayId == letterboxLifecycleEvent.displayId && Intrinsics.areEqual(this.taskBounds, letterboxLifecycleEvent.taskBounds) && Intrinsics.areEqual(this.letterboxBounds, letterboxLifecycleEvent.letterboxBounds) && Intrinsics.areEqual(this.containerToken, letterboxLifecycleEvent.containerToken) && Intrinsics.areEqual(this.taskLeash, letterboxLifecycleEvent.taskLeash) && Intrinsics.areEqual(this.activityLeash, letterboxLifecycleEvent.activityLeash) && this.isBubble == letterboxLifecycleEvent.isBubble && this.isTranslucent == letterboxLifecycleEvent.isTranslucent && this.supportsInput == letterboxLifecycleEvent.supportsInput && this.mainWindowHasRoundedCorners == letterboxLifecycleEvent.mainWindowHasRoundedCorners;
    }

    public final SurfaceControl getActivityLeash() {
        return this.activityLeash;
    }

    public final WindowContainerToken getContainerToken() {
        return this.containerToken;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final Rect getLetterboxBounds() {
        return this.letterboxBounds;
    }

    public final boolean getMainWindowHasRoundedCorners() {
        return this.mainWindowHasRoundedCorners;
    }

    public final boolean getSupportsInput() {
        return this.supportsInput;
    }

    public final Rect getTaskBounds() {
        return this.taskBounds;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public final SurfaceControl getTaskLeash() {
        return this.taskLeash;
    }

    public final LetterboxLifecycleEventType getType() {
        return this.type;
    }

    public int hashCode() {
        int iM = EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.taskBounds, MonoSpline$$ExternalSyntheticOutline0.m(this.displayId, MonoSpline$$ExternalSyntheticOutline0.m(this.taskId, this.type.hashCode() * 31, 31), 31), 31);
        Rect rect = this.letterboxBounds;
        int iHashCode = (iM + (rect == null ? 0 : rect.hashCode())) * 31;
        WindowContainerToken windowContainerToken = this.containerToken;
        int iHashCode2 = (iHashCode + (windowContainerToken == null ? 0 : windowContainerToken.hashCode())) * 31;
        SurfaceControl surfaceControl = this.taskLeash;
        int iHashCode3 = (iHashCode2 + (surfaceControl == null ? 0 : surfaceControl.hashCode())) * 31;
        SurfaceControl surfaceControl2 = this.activityLeash;
        return Boolean.hashCode(this.mainWindowHasRoundedCorners) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode3 + (surfaceControl2 != null ? surfaceControl2.hashCode() : 0)) * 31, 31, this.isBubble), 31, this.isTranslucent), 31, this.supportsInput);
    }

    public final boolean isBubble() {
        return this.isBubble;
    }

    public final boolean isTranslucent() {
        return this.isTranslucent;
    }

    public String toString() {
        LetterboxLifecycleEventType letterboxLifecycleEventType = this.type;
        int i = this.taskId;
        int i2 = this.displayId;
        Rect rect = this.taskBounds;
        Rect rect2 = this.letterboxBounds;
        WindowContainerToken windowContainerToken = this.containerToken;
        SurfaceControl surfaceControl = this.taskLeash;
        SurfaceControl surfaceControl2 = this.activityLeash;
        boolean z = this.isBubble;
        boolean z2 = this.isTranslucent;
        boolean z3 = this.supportsInput;
        boolean z4 = this.mainWindowHasRoundedCorners;
        StringBuilder sb = new StringBuilder("LetterboxLifecycleEvent(type=");
        sb.append(letterboxLifecycleEventType);
        sb.append(", taskId=");
        sb.append(i);
        sb.append(", displayId=");
        sb.append(i2);
        sb.append(", taskBounds=");
        sb.append(rect);
        sb.append(", letterboxBounds=");
        sb.append(rect2);
        sb.append(", containerToken=");
        sb.append(windowContainerToken);
        sb.append(", taskLeash=");
        sb.append(surfaceControl);
        sb.append(", activityLeash=");
        sb.append(surfaceControl2);
        sb.append(", isBubble=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isTranslucent=", ", supportsInput=", sb, z, z2);
        return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", mainWindowHasRoundedCorners=", ")", sb, z3, z4);
    }

    public LetterboxLifecycleEvent(LetterboxLifecycleEventType letterboxLifecycleEventType, int i, int i2, Rect rect, Rect rect2, WindowContainerToken windowContainerToken, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, boolean z, boolean z2, boolean z3, boolean z4) {
        this.type = letterboxLifecycleEventType;
        this.taskId = i;
        this.displayId = i2;
        this.taskBounds = rect;
        this.letterboxBounds = rect2;
        this.containerToken = windowContainerToken;
        this.taskLeash = surfaceControl;
        this.activityLeash = surfaceControl2;
        this.isBubble = z;
        this.isTranslucent = z2;
        this.supportsInput = z3;
        this.mainWindowHasRoundedCorners = z4;
    }
}
