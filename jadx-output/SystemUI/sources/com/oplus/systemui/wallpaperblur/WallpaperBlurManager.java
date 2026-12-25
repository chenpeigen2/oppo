package com.oplus.systemui.wallpaperblur;

import android.app.OplusWallpaperManager;
import android.app.WallpaperManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.view.View;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.core.view.DisplayShapeCompat$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.bluetooth.qsdialog.DeviceItem$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplusos.systemui.common.blurability.ext.BitmapExtKt;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.common.util.ThreadManager;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WallpaperBlurManager implements Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "WallpaperBlurManager";
    private final WallpaperBlurManager$colorChangeListener$1 colorChangeListener;
    private final WallpaperBlurManager$configurationListener$1 configurationListener;
    private final Context context;
    private Job currentJob;
    private Bitmap currentWallpaperBitmap;
    private BitmapDrawable currentWallpaperBlurDrawable;
    private Bitmap landPanelBitmap;
    public int lastOrientation;
    private Bitmap lastOriginalBitmap;
    private final LogBuffer logBuffer;
    public int overColor;
    private final OplusWallpaperManager oplusWallpaperManager = new OplusWallpaperManager();
    private HashMap<View, WallpaperBlurDrawable> wallpaperBlurViews = new HashMap<>();
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob(null).plus(Dispatchers.getMain()));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.wallpaperblur.WallpaperBlurManager$refreshCurrentWallpaperBlurDrawable$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.wallpaperblur.WallpaperBlurManager$refreshCurrentWallpaperBlurDrawable$1$1, reason: invalid class name and collision with other inner class name */
        final class C10091 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ WallpaperBlurManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10091(WallpaperBlurManager wallpaperBlurManager, Continuation continuation) {
                super(2, continuation);
                this.this$0 = wallpaperBlurManager;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C10091(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C10091) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                WallpaperBlurManager wallpaperBlurManager = this.this$0;
                wallpaperBlurManager.setOverColor(wallpaperBlurManager.currentWallpaperBitmap);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WallpaperBlurManager.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref$ObjectRef ref$ObjectRef;
            Ref$ObjectRef ref$ObjectRef2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                Ref$ObjectRef ref$ObjectRefM = DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                WallpaperBlurManager$refreshCurrentWallpaperBlurDrawable$1$blurBitmap$1 wallpaperBlurManager$refreshCurrentWallpaperBlurDrawable$1$blurBitmap$1 = new WallpaperBlurManager$refreshCurrentWallpaperBlurDrawable$1$blurBitmap$1(ref$ObjectRefM, WallpaperBlurManager.this, null);
                this.L$0 = ref$ObjectRefM;
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(io2, wallpaperBlurManager$refreshCurrentWallpaperBlurDrawable$1$blurBitmap$1, this);
                if (objWithContext != coroutine_suspended) {
                    ref$ObjectRef = ref$ObjectRefM;
                    obj = objWithContext;
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ref$ObjectRef2 = (Ref$ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                ((ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class)).setWallpaperBlurBitmap(WallpaperBlurManager.this.currentWallpaperBitmap);
                WallpaperBlurManager wallpaperBlurManager = WallpaperBlurManager.this;
                WallpaperBlurManager.access$updateDrawable(wallpaperBlurManager, wallpaperBlurManager.currentWallpaperBlurDrawable);
                WallpaperBlurManager.this.lastOriginalBitmap = (Bitmap) ref$ObjectRef2.element;
                WallpaperBlurManager wallpaperBlurManager2 = WallpaperBlurManager.this;
                wallpaperBlurManager2.logI("refreshCurrentWallpaperBlurDrawable done, viewCount=" + wallpaperBlurManager2.wallpaperBlurViews.size() + ", overColor=" + Integer.toHexString(WallpaperBlurManager.this.overColor));
                return Unit.INSTANCE;
            }
            ref$ObjectRef = (Ref$ObjectRef) this.L$0;
            ResultKt.throwOnFailure(obj);
            Bitmap bitmap = (Bitmap) obj;
            if (bitmap == null || bitmap.isRecycled()) {
                WallpaperBlurManager wallpaperBlurManager3 = WallpaperBlurManager.this;
                wallpaperBlurManager3.getClass();
                String strDescribeBitmap = WallpaperBlurManager.describeBitmap(bitmap);
                WallpaperBlurManager wallpaperBlurManager4 = WallpaperBlurManager.this;
                Bitmap bitmap2 = (Bitmap) ref$ObjectRef.element;
                wallpaperBlurManager4.getClass();
                String strDescribeBitmap2 = WallpaperBlurManager.describeBitmap(bitmap2);
                int size = WallpaperBlurManager.this.wallpaperBlurViews.size();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("blurBitmap is null or recycled, blurBitmap=", strDescribeBitmap, ", originalBitmap=", strDescribeBitmap2, ", viewCount=");
                sbM.append(size);
                WallpaperBlurManager.access$logE(wallpaperBlurManager3, sbM.toString());
                return Unit.INSTANCE;
            }
            WallpaperBlurManager.this.currentWallpaperBitmap = bitmap;
            WallpaperBlurManager wallpaperBlurManager5 = WallpaperBlurManager.this;
            wallpaperBlurManager5.currentWallpaperBlurDrawable = new BitmapDrawable(wallpaperBlurManager5.context.getResources(), bitmap);
            WallpaperBlurManager wallpaperBlurManager6 = WallpaperBlurManager.this;
            wallpaperBlurManager6.getClass();
            String strDescribeBitmap3 = WallpaperBlurManager.describeBitmap(bitmap);
            WallpaperBlurManager wallpaperBlurManager7 = WallpaperBlurManager.this;
            Bitmap bitmap3 = (Bitmap) ref$ObjectRef.element;
            wallpaperBlurManager7.getClass();
            wallpaperBlurManager6.logI("refreshCurrentWallpaperBlurDrawable compressed ready, blurBitmap=" + strDescribeBitmap3 + ", originalBitmap=" + WallpaperBlurManager.describeBitmap(bitmap3));
            CoroutineDispatcher io3 = Dispatchers.getIO();
            C10091 c10091 = new C10091(WallpaperBlurManager.this, null);
            this.L$0 = ref$ObjectRef;
            this.L$1 = SpillingKt.nullOutSpilledVariable(bitmap);
            this.label = 2;
            if (BuildersKt.withContext(io3, c10091, this) != coroutine_suspended) {
                ref$ObjectRef2 = ref$ObjectRef;
                ((ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class)).setWallpaperBlurBitmap(WallpaperBlurManager.this.currentWallpaperBitmap);
                WallpaperBlurManager wallpaperBlurManager8 = WallpaperBlurManager.this;
                WallpaperBlurManager.access$updateDrawable(wallpaperBlurManager8, wallpaperBlurManager8.currentWallpaperBlurDrawable);
                WallpaperBlurManager.this.lastOriginalBitmap = (Bitmap) ref$ObjectRef2.element;
                WallpaperBlurManager wallpaperBlurManager22 = WallpaperBlurManager.this;
                wallpaperBlurManager22.logI("refreshCurrentWallpaperBlurDrawable done, viewCount=" + wallpaperBlurManager22.wallpaperBlurViews.size() + ", overColor=" + Integer.toHexString(WallpaperBlurManager.this.overColor));
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
    }

    public WallpaperBlurManager(Context context, DumpManager dumpManager, ConfigurationController configurationController, LogBuffer logBuffer) {
        this.context = context;
        this.logBuffer = logBuffer;
        this.lastOrientation = context.getResources().getConfiguration().orientation;
        WallpaperBlurManager$colorChangeListener$1 wallpaperBlurManager$colorChangeListener$1 = new WallpaperBlurManager$colorChangeListener$1();
        wallpaperBlurManager$colorChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.colorChangeListener = wallpaperBlurManager$colorChangeListener$1;
        WallpaperBlurManager$configurationListener$1 wallpaperBlurManager$configurationListener$1 = new WallpaperBlurManager$configurationListener$1();
        wallpaperBlurManager$configurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationListener = wallpaperBlurManager$configurationListener$1;
        if (!ScrimUtil.isWallpaperBlurDisable()) {
            logI("addOnColorsChangedListener");
            Handler mainHandler = ThreadManager.Companion.getInstance().getMainHandler();
            if (mainHandler != null) {
                WallpaperManager.getInstance(context).addOnColorsChangedListener(wallpaperBlurManager$colorChangeListener$1, mainHandler, -1);
            }
        }
        if (!ScrimUtil.isWallpaperBlurDisable()) {
            logI("addConfigurationListener lastOrientation=" + this.lastOrientation);
            configurationController.addCallback(wallpaperBlurManager$configurationListener$1);
        }
        dumpManager.registerNormalDumpable(TAG, this);
    }

    public static final Bitmap access$cropWallpaperBitmapForNotificationPanel(WallpaperBlurManager wallpaperBlurManager, Bitmap bitmap, int i) {
        int i2;
        Bitmap bitmapCreateBitmap;
        if (bitmap != null && !bitmap.isRecycled() && i == 2) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i3 = wallpaperBlurManager.context.getResources().getDisplayMetrics().widthPixels;
            int i4 = wallpaperBlurManager.context.getResources().getDisplayMetrics().heightPixels;
            if (width > 0 && height > 0 && i3 > 0 && i4 > 0) {
                int iMax = Math.max(1, (i3 + 19) / 20);
                int iMax2 = Math.max(1, (i4 + 19) / 20);
                long j = iMax2;
                long j2 = width * j;
                long j3 = iMax;
                long j4 = height * j3;
                if (j2 == j4) {
                    i2 = width;
                    bitmapCreateBitmap = bitmap;
                } else if (j2 > j4) {
                    int i5 = (int) (j4 / j);
                    i2 = width;
                    int iCoerceIn = RangesKt___RangesKt.coerceIn(i5, 1, i2);
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (i2 - iCoerceIn) / 2, 0, iCoerceIn, height);
                    bitmapCreateBitmap.getClass();
                } else {
                    i2 = width;
                    int iCoerceIn2 = RangesKt___RangesKt.coerceIn((int) (j2 / j3), 1, height);
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, (height - iCoerceIn2) / 2, i2, iCoerceIn2);
                    bitmapCreateBitmap.getClass();
                }
                if (bitmapCreateBitmap.getWidth() == iMax && bitmapCreateBitmap.getHeight() == iMax2) {
                    StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("cropWallpaperBitmapForNotificationPanel src=", i2, height, SurfaceAnimValueHolder.PROPERTY_X, " already target=");
                    RectList$$ExternalSyntheticOutline0.m(iMax, iMax2, SurfaceAnimValueHolder.PROPERTY_X, ", screen=", sbM);
                    sbM.append(i3);
                    sbM.append(SurfaceAnimValueHolder.PROPERTY_X);
                    sbM.append(i4);
                    wallpaperBlurManager.logI(sbM.toString());
                    return bitmapCreateBitmap;
                }
                int width2 = bitmapCreateBitmap.getWidth();
                int height2 = bitmapCreateBitmap.getHeight();
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, iMax, iMax2, true);
                if (bitmapCreateBitmap != bitmap && bitmapCreateBitmap != bitmapCreateScaledBitmap && !bitmapCreateBitmap.isRecycled()) {
                    bitmapCreateBitmap.recycle();
                }
                StringBuilder sbM2 = FloatList$$ExternalSyntheticOutline0.m("cropWallpaperBitmapForNotificationPanel src=", i2, height, SurfaceAnimValueHolder.PROPERTY_X, " -> crop=");
                RectList$$ExternalSyntheticOutline0.m(width2, height2, SurfaceAnimValueHolder.PROPERTY_X, " -> target=", sbM2);
                RectList$$ExternalSyntheticOutline0.m(iMax, iMax2, SurfaceAnimValueHolder.PROPERTY_X, ", screen=", sbM2);
                sbM2.append(i3);
                sbM2.append(SurfaceAnimValueHolder.PROPERTY_X);
                sbM2.append(i4);
                wallpaperBlurManager.logI(sbM2.toString());
                return bitmapCreateScaledBitmap;
            }
        }
        return bitmap;
    }

    public static final void access$logE(WallpaperBlurManager wallpaperBlurManager, String str) {
        wallpaperBlurManager.getClass();
        LogUtil.e$default(LogUtil.TAG_COMMON, TAG, str, null, 8);
        wallpaperBlurManager.logBuffer.log(TAG, LogLevel.ERROR, str, (Throwable) null);
    }

    public static final void access$updateDrawable(WallpaperBlurManager wallpaperBlurManager, BitmapDrawable bitmapDrawable) {
        wallpaperBlurManager.logI("updateDrawable dispatch to " + wallpaperBlurManager.wallpaperBlurViews.size() + " views, drawable=" + wallpaperBlurManager.currentWallpaperBlurDrawable + ", bitmap=" + describeBitmap(wallpaperBlurManager.currentWallpaperBitmap) + ", overColor=" + Integer.toHexString(wallpaperBlurManager.overColor));
        for (WallpaperBlurDrawable wallpaperBlurDrawable : wallpaperBlurManager.wallpaperBlurViews.values()) {
            wallpaperBlurDrawable.setDrawableConfig(bitmapDrawable, wallpaperBlurManager.overColor);
            wallpaperBlurDrawable.invalidateSelf();
        }
    }

    public static String describeBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            return "null";
        }
        if (bitmap.isRecycled()) {
            return bitmap + " (recycled)";
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int byteCount = bitmap.getByteCount();
        int allocationByteCount = bitmap.getAllocationByteCount();
        Bitmap.Config config = bitmap.getConfig();
        StringBuilder sb = new StringBuilder();
        sb.append(bitmap);
        sb.append(" size=");
        sb.append(width);
        sb.append(SurfaceAnimValueHolder.PROPERTY_X);
        sb.append(height);
        DisplayShapeCompat$$ExternalSyntheticOutline0.m(byteCount, allocationByteCount, " byteCount=", " allocationByteCount=", sb);
        sb.append(" config=");
        sb.append(config);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setOverColor(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        Integer bitmapBrightness = BitmapExtKt.getBitmapBrightness(bitmap);
        if (bitmapBrightness == null) {
            logI("getBitmapBrightness null, bitmap=".concat(describeBitmap(bitmap)));
            return;
        }
        int iIntValue = bitmapBrightness.intValue();
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(iIntValue, "getBitmapBrightness = "), null, 8);
        this.logBuffer.log(TAG, LogLevel.INFO, ListPopupWindow$$ExternalSyntheticOutline0.m(iIntValue, "getBitmapBrightness = "), (Throwable) null);
        double d = iIntValue;
        Context context = this.context;
        this.overColor = d > 38.25d ? context.getColor(R.color.oplus_qs_panel_bg_light_color) : context.getColor(R.color.oplus_qs_panel_bg_dark_color);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002c  */
    @Override // com.android.systemui.Dumpable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void dump(java.io.PrintWriter r10, java.lang.String[] r11) {
        /*
            r9 = this;
            java.lang.String r11 = "WallpaperBlurManager:dump start!!!"
            r10.println(r11)
            android.graphics.Bitmap r11 = r9.currentWallpaperBitmap
            java.lang.String r11 = describeBitmap(r11)
            android.graphics.Bitmap r0 = r9.lastOriginalBitmap
            java.lang.String r0 = describeBitmap(r0)
            android.graphics.drawable.BitmapDrawable r1 = r9.currentWallpaperBlurDrawable
            java.util.HashMap<android.view.View, com.oplus.systemui.wallpaperblur.WallpaperBlurDrawable> r2 = r9.wallpaperBlurViews
            int r2 = r2.size()
            int r3 = r9.overColor
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            kotlinx.coroutines.Job r4 = r9.currentJob
            r5 = 0
            if (r4 == 0) goto L2c
            boolean r4 = r4.isActive()
            r6 = 1
            if (r4 != r6) goto L2c
            goto L2d
        L2c:
            r6 = r5
        L2d:
            java.lang.String r4 = ", lastOriginalBitmap:"
            java.lang.String r7 = ", currentWallpaperBlurDrawable:"
            java.lang.String r8 = "currentWallpaperBitmap:"
            java.lang.StringBuilder r11 = androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1.m(r8, r11, r4, r0, r7)
            r11.append(r1)
            java.lang.String r0 = ", viewCount="
            r11.append(r0)
            r11.append(r2)
            java.lang.String r0 = ", overColor="
            r11.append(r0)
            r11.append(r3)
            java.lang.String r0 = ", jobActive="
            r11.append(r0)
            r11.append(r6)
            java.lang.String r11 = r11.toString()
            r10.println(r11)
            java.util.HashMap<android.view.View, com.oplus.systemui.wallpaperblur.WallpaperBlurDrawable> r9 = r9.wallpaperBlurViews
            java.util.Set r9 = r9.entrySet()
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        L65:
            boolean r11 = r9.hasNext()
            if (r11 == 0) goto La5
            java.lang.Object r11 = r9.next()
            int r0 = r5 + 1
            if (r5 < 0) goto La0
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            java.lang.Object r1 = r11.getKey()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "wallpaperBlurViews["
            r2.<init>(r3)
            r2.append(r5)
            java.lang.String r3 = "] view="
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r10.println(r1)
            java.lang.Object r11 = r11.getValue()
            com.oplus.systemui.wallpaperblur.WallpaperBlurDrawable r11 = (com.oplus.systemui.wallpaperblur.WallpaperBlurDrawable) r11
            java.lang.String r1 = "  "
            r11.dump(r10, r1)
            r5 = r0
            goto L65
        La0:
            kotlin.collections.CollectionsKt__CollectionsKt.throwIndexOverflow()
            r9 = 0
            throw r9
        La5:
            java.lang.String r9 = "WallpaperBlurManager:dump end!!!"
            r10.println(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.wallpaperblur.WallpaperBlurManager.dump(java.io.PrintWriter, java.lang.String[]):void");
    }

    public final void logI(String str) {
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, str, null, 8);
        this.logBuffer.log(TAG, LogLevel.INFO, str, (Throwable) null);
    }

    public final void refreshCurrentWallpaperBlurDrawable(String str) {
        Job job = this.currentJob;
        boolean z = false;
        if (job != null && job.isActive()) {
            z = true;
        }
        Job job2 = this.currentJob;
        if (job2 != null) {
            Job.Key key = Job.Key;
            job2.cancel(null);
        }
        logI("refreshCurrentWallpaperBlurDrawable start reason=" + str + " cancelPrev=" + z);
        this.currentJob = BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3);
    }

    public final void releaseWallpaperBlurDrawableForView(View view) {
        this.wallpaperBlurViews.remove(view);
        logI("releaseWallpaperBlurDrawableForView size=" + this.wallpaperBlurViews.size() + ", view=" + view);
    }

    public final WallpaperBlurDrawable requireWallpaperBlurDrawableForView(View view, boolean z) {
        if (this.lastOriginalBitmap == null) {
            refreshCurrentWallpaperBlurDrawable("requireWallpaperBlurDrawableForView");
        }
        if (this.wallpaperBlurViews.get(view) != null) {
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("requireWallpaperBlurDrawableForView reuse size=", this.wallpaperBlurViews.size(), ", hasBlurDrawable=", ", view=", this.currentWallpaperBlurDrawable != null);
            sbM.append(view);
            logI(sbM.toString());
            return this.wallpaperBlurViews.get(view);
        }
        WallpaperBlurDrawable wallpaperBlurDrawable = new WallpaperBlurDrawable(z, this.logBuffer);
        this.wallpaperBlurViews.put(view, wallpaperBlurDrawable);
        wallpaperBlurDrawable.setDrawableConfig(this.currentWallpaperBlurDrawable, this.overColor);
        int size = this.wallpaperBlurViews.size();
        boolean z2 = this.currentWallpaperBlurDrawable != null;
        String strDescribeBitmap = describeBitmap(this.lastOriginalBitmap);
        StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m("requireWallpaperBlurDrawableForView create size=", size, ", isOverlayEnabled=", ", hasBlurDrawable=", z);
        DeviceItem$$ExternalSyntheticOutline0.m(", lastOriginal=", strDescribeBitmap, ", view=", sbM2, z2);
        sbM2.append(view);
        logI(sbM2.toString());
        return wallpaperBlurDrawable;
    }
}
