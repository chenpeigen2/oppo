package com.android.systemui.statusbar.layout;

import android.app.WallpaperManager;
import android.graphics.Color;
import android.os.Handler;
import android.os.RemoteException;
import android.view.IWindowManager;
import com.android.systemui.CoreStartable;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LetterboxBackgroundProvider implements CoreStartable {
    private final Executor backgroundExecutor;
    public boolean isLetterboxBackgroundMultiColored;
    public int letterboxBackgroundColor = -16777216;
    private final Handler mainHandler;
    private final WallpaperManager.OnColorsChangedListener wallpaperColorsListener;
    private final WallpaperManager wallpaperManager;
    private final IWindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.layout.LetterboxBackgroundProvider$fetchBackgroundColorInfo$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ LetterboxBackgroundProvider this$0;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                LetterboxBackgroundProvider letterboxBackgroundProvider = this.this$0;
                letterboxBackgroundProvider.isLetterboxBackgroundMultiColored = letterboxBackgroundProvider.windowManager.isLetterboxBackgroundMultiColored();
                LetterboxBackgroundProvider letterboxBackgroundProvider2 = this.this$0;
                letterboxBackgroundProvider2.letterboxBackgroundColor = letterboxBackgroundProvider2.windowManager.getLetterboxBackgroundColorInArgb();
            } catch (RemoteException e) {
                e.rethrowFromSystemServer().getClass();
            }
        }
    }

    public LetterboxBackgroundProvider(IWindowManager iWindowManager, Executor executor, WallpaperManager wallpaperManager, Handler handler) {
        this.windowManager = iWindowManager;
        this.backgroundExecutor = executor;
        this.wallpaperManager = wallpaperManager;
        this.mainHandler = handler;
        LetterboxBackgroundProvider$wallpaperColorsListener$1 letterboxBackgroundProvider$wallpaperColorsListener$1 = new LetterboxBackgroundProvider$wallpaperColorsListener$1();
        letterboxBackgroundProvider$wallpaperColorsListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wallpaperColorsListener = letterboxBackgroundProvider$wallpaperColorsListener$1;
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println(StringsKt__IndentKt.trimIndent("\n           letterboxBackgroundColor: " + Color.valueOf(this.letterboxBackgroundColor) + "\n           isLetterboxBackgroundMultiColored: " + this.isLetterboxBackgroundMultiColored + "\n       "));
    }

    public final void fetchBackgroundColorInfo() {
        Executor executor = this.backgroundExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    public final int getLetterboxBackgroundColor() {
        return this.letterboxBackgroundColor;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        fetchBackgroundColorInfo();
        this.wallpaperManager.addOnColorsChangedListener(this.wallpaperColorsListener, this.mainHandler, -1);
    }
}
