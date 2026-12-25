package com.android.wm.shell.compatui.letterbox.state;

import android.content.res.Configuration;
import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LetterboxTaskInfoState {
    private final Configuration configuration;
    private final SurfaceControl containerLeash;
    private final WindowContainerToken containerToken;
    private final int parentTaskId;
    private final int taskId;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ LetterboxTaskInfoState(android.window.WindowContainerToken r2, android.view.SurfaceControl r3, int r4, int r5, android.content.res.Configuration r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
        /*
            r1 = this;
            r8 = r7 & 1
            if (r8 == 0) goto L5
            r2 = 0
        L5:
            r8 = r7 & 4
            r0 = -1
            if (r8 == 0) goto Lb
            r4 = r0
        Lb:
            r7 = r7 & 8
            if (r7 == 0) goto L16
            r7 = r0
            r5 = r3
            r8 = r6
            r3 = r1
            r6 = r4
        L14:
            r4 = r2
            goto L1c
        L16:
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            goto L14
        L1c:
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoState.<init>(android.window.WindowContainerToken, android.view.SurfaceControl, int, int, android.content.res.Configuration, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public static /* synthetic */ LetterboxTaskInfoState copy$default(LetterboxTaskInfoState letterboxTaskInfoState, WindowContainerToken windowContainerToken, SurfaceControl surfaceControl, int i, int i2, Configuration configuration, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            windowContainerToken = letterboxTaskInfoState.containerToken;
        }
        if ((i3 & 2) != 0) {
            surfaceControl = letterboxTaskInfoState.containerLeash;
        }
        if ((i3 & 4) != 0) {
            i = letterboxTaskInfoState.taskId;
        }
        if ((i3 & 8) != 0) {
            i2 = letterboxTaskInfoState.parentTaskId;
        }
        if ((i3 & 16) != 0) {
            configuration = letterboxTaskInfoState.configuration;
        }
        Configuration configuration2 = configuration;
        int i4 = i;
        return letterboxTaskInfoState.copy(windowContainerToken, surfaceControl, i4, i2, configuration2);
    }

    public final WindowContainerToken component1() {
        return this.containerToken;
    }

    public final SurfaceControl component2() {
        return this.containerLeash;
    }

    public final int component3() {
        return this.taskId;
    }

    public final int component4() {
        return this.parentTaskId;
    }

    public final Configuration component5() {
        return this.configuration;
    }

    public final LetterboxTaskInfoState copy(WindowContainerToken windowContainerToken, SurfaceControl surfaceControl, int i, int i2, Configuration configuration) {
        return new LetterboxTaskInfoState(windowContainerToken, surfaceControl, i, i2, configuration);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LetterboxTaskInfoState)) {
            return false;
        }
        LetterboxTaskInfoState letterboxTaskInfoState = (LetterboxTaskInfoState) obj;
        return Intrinsics.areEqual(this.containerToken, letterboxTaskInfoState.containerToken) && Intrinsics.areEqual(this.containerLeash, letterboxTaskInfoState.containerLeash) && this.taskId == letterboxTaskInfoState.taskId && this.parentTaskId == letterboxTaskInfoState.parentTaskId && Intrinsics.areEqual(this.configuration, letterboxTaskInfoState.configuration);
    }

    public final Configuration getConfiguration() {
        return this.configuration;
    }

    public final SurfaceControl getContainerLeash() {
        return this.containerLeash;
    }

    public final WindowContainerToken getContainerToken() {
        return this.containerToken;
    }

    public final int getParentTaskId() {
        return this.parentTaskId;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public int hashCode() {
        WindowContainerToken windowContainerToken = this.containerToken;
        return this.configuration.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.parentTaskId, MonoSpline$$ExternalSyntheticOutline0.m(this.taskId, (this.containerLeash.hashCode() + ((windowContainerToken == null ? 0 : windowContainerToken.hashCode()) * 31)) * 31, 31), 31);
    }

    public String toString() {
        WindowContainerToken windowContainerToken = this.containerToken;
        SurfaceControl surfaceControl = this.containerLeash;
        int i = this.taskId;
        int i2 = this.parentTaskId;
        Configuration configuration = this.configuration;
        StringBuilder sb = new StringBuilder("LetterboxTaskInfoState(containerToken=");
        sb.append(windowContainerToken);
        sb.append(", containerLeash=");
        sb.append(surfaceControl);
        sb.append(", taskId=");
        RectList$$ExternalSyntheticOutline0.m(i, i2, ", parentTaskId=", ", configuration=", sb);
        sb.append(configuration);
        sb.append(")");
        return sb.toString();
    }

    public LetterboxTaskInfoState(WindowContainerToken windowContainerToken, SurfaceControl surfaceControl, int i, int i2, Configuration configuration) {
        this.containerToken = windowContainerToken;
        this.containerLeash = surfaceControl;
        this.taskId = i;
        this.parentTaskId = i2;
        this.configuration = configuration;
    }
}
