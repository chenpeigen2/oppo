package com.android.wm.shell.common;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.Trace;
import android.view.SurfaceControl;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.R;
import com.android.wm.shell.shared.annotations.ShellDesktopThread;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ShellDesktopThread
/* loaded from: classes7.dex */
public final class MultiDisplayDragMoveIndicatorSurface {
    private static final float ALPHA_FOR_MOVE_INDICATOR_ON_DISPLAY_WITH_CURSOR = 1.0f;
    private static final float ALPHA_FOR_MOVE_INDICATOR_ON_NON_CURSOR_DISPLAY = 0.7f;
    public static final Companion Companion = new Companion(null);
    private static final int MOVE_INDICATOR_LAYER = 70000;
    private static final String TAG = "MultiDisplayDragMoveIndicatorSurface";
    private final float cornerRadius;
    private SurfaceControl surface;
    private Visibility visibility = Visibility.INVISIBLE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Factory {
        public final MultiDisplayDragMoveIndicatorSurface create(Context context, SurfaceControl surfaceControl) {
            return new MultiDisplayDragMoveIndicatorSurface(context, surfaceControl);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Visibility {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Visibility[] $VALUES;
        public static final Visibility INVISIBLE = new Visibility("INVISIBLE", 0);
        public static final Visibility TRANSLUCENT = new Visibility("TRANSLUCENT", 1);
        public static final Visibility VISIBLE = new Visibility("VISIBLE", 2);

        private static final /* synthetic */ Visibility[] $values() {
            return new Visibility[]{INVISIBLE, TRANSLUCENT, VISIBLE};
        }

        static {
            Visibility[] visibilityArr$values = $values();
            $VALUES = visibilityArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(visibilityArr$values);
        }

        private Visibility(String str, int i) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Visibility.values().length];
            try {
                iArr[Visibility.VISIBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Visibility.TRANSLUCENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Visibility.INVISIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MultiDisplayDragMoveIndicatorSurface(Context context, SurfaceControl surfaceControl) {
        this.cornerRadius = context.getResources().getDimensionPixelSize(R.dimen.desktop_windowing_freeform_rounded_corner_radius);
        Trace.beginSection("DragIndicatorSurface#init");
        this.surface = SurfaceControl.mirrorSurface(surfaceControl);
        Trace.endSection();
    }

    public final void dispose(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.surface;
        if (surfaceControl != null) {
            transaction.remove(surfaceControl);
        }
        this.surface = null;
    }

    public final void relayout(Rect rect, SurfaceControl.Transaction transaction, Visibility visibility) {
        Visibility visibility2 = this.visibility;
        Visibility visibility3 = Visibility.INVISIBLE;
        if (visibility2 == visibility3 && visibility == visibility3) {
            return;
        }
        this.visibility = visibility;
        SurfaceControl surfaceControl = this.surface;
        if (surfaceControl == null) {
            return;
        }
        transaction.setCornerRadius(surfaceControl, this.cornerRadius).setPosition(surfaceControl, rect.left, rect.top);
        int i = WhenMappings.$EnumSwitchMapping$0[this.visibility.ordinal()];
        if (i == 1) {
            transaction.setAlpha(surfaceControl, 1.0f);
        } else if (i == 2) {
            transaction.setAlpha(surfaceControl, ALPHA_FOR_MOVE_INDICATOR_ON_NON_CURSOR_DISPLAY);
        } else {
            if (i == 3) {
                return;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        }
    }

    public final void show(SurfaceControl.Transaction transaction, ActivityManager.RunningTaskInfo runningTaskInfo, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, int i, Rect rect, Visibility visibility, float f) {
        SurfaceControl surfaceControl = this.surface;
        if (surfaceControl == null) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "Cannot show drag indicator for Task %d on Display %d because indicator surface is null.", new Object[]{Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(i)});
            return;
        }
        rootTaskDisplayAreaOrganizer.reparentToDisplayArea(i, surfaceControl, transaction);
        relayout(rect, transaction, visibility);
        transaction.show(surfaceControl).setLayer(surfaceControl, MOVE_INDICATOR_LAYER).setScale(surfaceControl, f, f);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
