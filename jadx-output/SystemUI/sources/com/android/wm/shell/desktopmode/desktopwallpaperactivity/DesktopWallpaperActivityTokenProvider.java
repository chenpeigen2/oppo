package com.android.wm.shell.desktopmode.desktopwallpaperactivity;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.SparseArray;
import android.window.WindowContainerToken;
import androidx.core.util.SparseArrayKt;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.sequences.SequencesKt__SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopWallpaperActivityTokenProvider {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DesktopWallpaperActivityTokenProvider";
    private final SparseArray<WindowContainerToken> wallpaperActivityTokenByDisplayId = new SparseArray<>();

    public static /* synthetic */ WindowContainerToken getToken$default(DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return desktopWallpaperActivityTokenProvider.getToken(i);
    }

    private final void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static /* synthetic */ void removeToken$default(DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        desktopWallpaperActivityTokenProvider.removeToken(i);
    }

    public static /* synthetic */ void setToken$default(DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, WindowContainerToken windowContainerToken, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        desktopWallpaperActivityTokenProvider.setToken(windowContainerToken, i);
    }

    public final WindowContainerToken getToken(int i) {
        return this.wallpaperActivityTokenByDisplayId.get(i);
    }

    public final void removeToken(WindowContainerToken windowContainerToken) {
        Object next;
        Iterator<Object> it = SequencesKt__SequencesKt.asSequence(SparseArrayKt.keyIterator(this.wallpaperActivityTokenByDisplayId)).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(this.wallpaperActivityTokenByDisplayId.get(((Number) next).intValue()), windowContainerToken)) {
                break;
            }
        }
        Integer num = (Integer) next;
        if (num != null) {
            logV("Remove desktop wallpaper activity token for display %d", num);
            this.wallpaperActivityTokenByDisplayId.delete(num.intValue());
        }
    }

    public final void setToken(WindowContainerToken windowContainerToken, int i) {
        logV("Setting desktop wallpaper activity token for display %d", Integer.valueOf(i));
        this.wallpaperActivityTokenByDisplayId.set(i, windowContainerToken);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final void removeToken(int i) {
        logV("Remove desktop wallpaper activity token for display %d", Integer.valueOf(i));
        this.wallpaperActivityTokenByDisplayId.delete(i);
    }
}
