package com.android.systemui.shared.regionsampling;

import android.app.WallpaperColors;
import android.app.WallpaperManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.Display;
import android.view.View;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.recordissue.IssueRecordingState;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class RegionSampler implements WallpaperManager.LocalWallpaperColorConsumer {
    public static final Companion Companion = new Companion();
    private static final String TAG = "RegionSampler";
    private final Executor bgExecutor;
    public int darkForegroundColor;
    private final Point displaySize;
    private WallpaperColors initialSampling;
    public final boolean isLockscreen;
    private final RegionSampler$layoutChangedListener$1 layoutChangedListener;
    public int lightForegroundColor;
    private final Executor mainExecutor;
    private RegionDarkness regionDarkness;
    public final boolean regionSamplingEnabled;
    private final View sampledView;
    private Rect samplingBounds;
    private final int[] tmpScreenLocation;
    private final Function0 updateForegroundColor;
    private final WallpaperManager wallpaperManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.regionsampling.RegionSampler$startRegionSampler$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ RectF $sampledRegionWithOffset;
        public /* synthetic */ RegionSampler this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            WallpaperColors wallpaperColors;
            switch (this.$r8$classId) {
                case 0:
                    RegionSampler regionSampler = this.this$0;
                    WallpaperManager wallpaperManager = regionSampler.getWallpaperManager();
                    int i = 1;
                    if (wallpaperManager != null) {
                        wallpaperColors = wallpaperManager.getWallpaperColors(this.this$0.isLockscreen ? 2 : 1);
                    } else {
                        wallpaperColors = null;
                    }
                    regionSampler.initialSampling = wallpaperColors;
                    Executor mainExecutor = this.this$0.getMainExecutor();
                    if (mainExecutor != null) {
                        RegionSampler regionSampler2 = this.this$0;
                        RectF rectF = this.$sampledRegionWithOffset;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
                        anonymousClass1.this$0 = regionSampler2;
                        anonymousClass1.$sampledRegionWithOffset = rectF;
                        VarHandle.storeStoreFence();
                        mainExecutor.execute(anonymousClass1);
                        break;
                    }
                    break;
                default:
                    RegionSampler regionSampler3 = this.this$0;
                    regionSampler3.onColorsChanged(this.$sampledRegionWithOffset, regionSampler3.initialSampling);
                    break;
            }
        }
    }

    public RegionSampler(View view, Executor executor, Executor executor2, boolean z, boolean z2, WallpaperManager wallpaperManager, Function0 function0) {
        Context context;
        Display display;
        this.sampledView = view;
        this.mainExecutor = executor;
        this.bgExecutor = executor2;
        this.regionSamplingEnabled = z;
        this.isLockscreen = z2;
        this.wallpaperManager = wallpaperManager;
        this.updateForegroundColor = function0;
        this.regionDarkness = RegionDarkness.DEFAULT;
        this.samplingBounds = new Rect();
        this.tmpScreenLocation = new int[2];
        this.lightForegroundColor = -1;
        this.darkForegroundColor = -16777216;
        Point point = new Point();
        this.displaySize = point;
        RegionSampler$layoutChangedListener$1 regionSampler$layoutChangedListener$1 = new RegionSampler$layoutChangedListener$1();
        regionSampler$layoutChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.layoutChangedListener = regionSampler$layoutChangedListener$1;
        if (view == null || (context = view.getContext()) == null || (display = context.getDisplay()) == null) {
            return;
        }
        display.getSize(point);
    }

    public static /* synthetic */ void getDisplaySize$annotations() {
    }

    public final RectF calculateScreenLocation(View view) {
        int[] iArr = this.tmpScreenLocation;
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        Rect rect = this.samplingBounds;
        rect.left = i;
        rect.top = i2;
        rect.right = view.getWidth() + i;
        this.samplingBounds.bottom = view.getHeight() + i2;
        Rect rect2 = this.samplingBounds;
        int i3 = rect2.right;
        Point point = this.displaySize;
        int i4 = point.x;
        if (i3 > i4) {
            rect2.right = i4;
        }
        int i5 = rect2.bottom;
        int i6 = point.y;
        if (i5 > i6) {
            rect2.bottom = i6;
        }
        return new RectF(this.samplingBounds);
    }

    public final RectF convertBounds(RectF rectF) {
        Point point = this.displaySize;
        int i = point.x;
        int i2 = point.y;
        RectF rectF2 = new RectF();
        float f = i;
        rectF2.left = ((rectF.left / f) + 0.0f) / 1.0f;
        rectF2.right = ((rectF.right / f) + 0.0f) / 1.0f;
        float f2 = i2;
        rectF2.top = rectF.top / f2;
        rectF2.bottom = rectF.bottom / f2;
        return rectF2;
    }

    public final int currentForegroundColor() {
        return this.regionDarkness.isDark() ? this.lightForegroundColor : this.darkForegroundColor;
    }

    public final RegionDarkness currentRegionDarkness() {
        return this.regionDarkness;
    }

    public final void dump(PrintWriter printWriter) {
        printWriter.println("[RegionSampler]");
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "regionSamplingEnabled: ", this.regionSamplingEnabled);
        printWriter.println("regionDarkness: " + this.regionDarkness);
        ActionReceiver$$ExternalSyntheticOutline1.m("lightForegroundColor: ", Integer.toHexString(this.lightForegroundColor), printWriter);
        ActionReceiver$$ExternalSyntheticOutline1.m("darkForegroundColor: ", Integer.toHexString(this.darkForegroundColor), printWriter);
        printWriter.println("passed-in sampledView: " + this.sampledView);
        printWriter.println("calculated samplingBounds: " + this.samplingBounds);
        printWriter.println("sampledView width: " + this.sampledView.getWidth() + ", sampledView height: " + this.sampledView.getHeight());
        Point point = this.displaySize;
        printWriter.println("screen width: " + point.x + ", screen height: " + point.y);
        RectF rectFCalculateScreenLocation = calculateScreenLocation(this.sampledView);
        if (rectFCalculateScreenLocation == null) {
            rectFCalculateScreenLocation = new RectF();
        }
        printWriter.println("sampledRegionWithOffset: " + convertBounds(rectFCalculateScreenLocation));
        String str = this.isLockscreen ? "lockscreen" : "homescreen";
        printWriter.println("initialSampling for " + str + IssueRecordingState.TAG_TITLE_DELIMITER + this.initialSampling);
    }

    public final Executor getBgExecutor() {
        return this.bgExecutor;
    }

    public final Point getDisplaySize() {
        return this.displaySize;
    }

    public final Executor getMainExecutor() {
        return this.mainExecutor;
    }

    public final boolean getRegionSamplingEnabled() {
        return this.regionSamplingEnabled;
    }

    public final View getSampledView() {
        return this.sampledView;
    }

    public final Function0 getUpdateForegroundColor() {
        return this.updateForegroundColor;
    }

    public final WallpaperManager getWallpaperManager() {
        return this.wallpaperManager;
    }

    public void onColorsChanged(RectF rectF, WallpaperColors wallpaperColors) {
        boolean z = false;
        if (wallpaperColors != null && (wallpaperColors.getColorHints() & 1) == 1) {
            z = true;
        }
        this.regionDarkness = !z ? RegionDarkness.DARK : RegionDarkness.LIGHT;
        this.updateForegroundColor.invoke();
    }

    public final void startRegionSampler() {
        if (this.regionSamplingEnabled) {
            this.sampledView.addOnLayoutChangeListener(this.layoutChangedListener);
            RectF rectFCalculateScreenLocation = calculateScreenLocation(this.sampledView);
            if (rectFCalculateScreenLocation == null || rectFCalculateScreenLocation.isEmpty()) {
                return;
            }
            RectF rectFConvertBounds = convertBounds(rectFCalculateScreenLocation);
            if (rectFConvertBounds.left < 0.0d || rectFConvertBounds.right > 1.0d || rectFConvertBounds.top < 0.0d || rectFConvertBounds.bottom > 1.0d) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(rectFConvertBounds);
            WallpaperManager wallpaperManager = this.wallpaperManager;
            if (wallpaperManager != null) {
                wallpaperManager.addOnColorsChangedListener(this, arrayList, this.isLockscreen ? 2 : 1);
            }
            Executor executor = this.bgExecutor;
            if (executor != null) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                anonymousClass1.this$0 = this;
                anonymousClass1.$sampledRegionWithOffset = rectFConvertBounds;
                VarHandle.storeStoreFence();
                executor.execute(anonymousClass1);
            }
        }
    }

    public final void stopRegionSampler() {
        WallpaperManager wallpaperManager = this.wallpaperManager;
        if (wallpaperManager != null) {
            wallpaperManager.removeOnColorsChangedListener(this);
        }
        this.sampledView.removeOnLayoutChangeListener(this.layoutChangedListener);
    }

    public RegionSampler(View view, Executor executor, Executor executor2, boolean z, boolean z2, Function0 function0) {
        this(view, executor, executor2, z, z2, function0, 32);
    }

    public RegionSampler(View view, Executor executor, Executor executor2, boolean z, Function0 function0) {
        this(view, executor, executor2, z, false, function0, 48);
    }

    public /* synthetic */ RegionSampler(View view, Executor executor, Executor executor2, boolean z, boolean z2, Function0 function0, int i) {
        this(view, executor, executor2, z, (i & 16) != 0 ? false : z2, WallpaperManager.getInstance(view.getContext()), function0);
    }
}
