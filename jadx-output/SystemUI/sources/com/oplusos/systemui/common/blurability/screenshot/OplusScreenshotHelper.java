package com.oplusos.systemui.common.blurability.screenshot;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.OplusWindowManager;
import android.view.WindowManager;
import com.oplus.systemui.aod.utils.NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.blurability.report.ReportManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusScreenshotHelper {
    private static final String TAG = "OplusScreenshotHelper";
    public static volatile boolean needCheckPureBlack;
    private static volatile Job resetPureBlackJob;
    public static final OplusScreenshotHelper INSTANCE = new OplusScreenshotHelper();
    private static final OplusWindowManager oplusWindowManager = new OplusWindowManager();
    private static final DisplayMetrics dm = new DisplayMetrics();
    private static final Lazy scope$delegate = LazyKt__LazyJVMKt.lazy(new OplusScreenshotHelper$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.blurability.screenshot.OplusScreenshotHelper$capture$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OplusScreenshotHelper.this.capture(null, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.blurability.screenshot.OplusScreenshotHelper$start$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C23211 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C23211(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OplusScreenshotHelper.this.start(null, null, null, null, this);
        }
    }

    public static Object getDefaultBitmap(Function0 function0, Context context, float f, String str) {
        Object objM10817constructorimpl;
        Bitmap bitmap;
        if (function0 == null) {
            return null;
        }
        try {
            Object objInvoke = function0.invoke();
            Drawable drawable = (Drawable) objInvoke;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "OplusScreenshotHelper-->".concat("[getDefaultBitmap] wallpaperManager.drawable = " + drawable));
            }
            Drawable drawable2 = (Drawable) objInvoke;
            if (drawable2 == null) {
                bitmap = null;
            } else if (drawable2 instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable2).getBitmap();
            } else {
                ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(dm);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (r1.widthPixels * f), (int) (r1.heightPixels * f), Bitmap.Config.RGB_565);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
                drawable2.draw(canvas);
                bitmap = bitmapCreateBitmap;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(bitmap);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(LogUtil.TAG_COMMON, TAG, "[getDefaultBitmap] " + thM10818exceptionOrNullimpl.getMessage(), null, 8);
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = null;
        }
        Bitmap bitmap2 = (Bitmap) objM10817constructorimpl;
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "[getDefaultBitmap] return " + bitmap2, null, 8);
        if (bitmap2 == null) {
            OplusScreenshotHelper$$ExternalSyntheticLambda2 oplusScreenshotHelper$$ExternalSyntheticLambda2 = new OplusScreenshotHelper$$ExternalSyntheticLambda2();
            oplusScreenshotHelper$$ExternalSyntheticLambda2.f$0 = str;
            VarHandle.storeStoreFence();
            ReportManager.INSTANCE.report("event_capture_workaround_failed", oplusScreenshotHelper$$ExternalSyntheticLambda2);
        }
        return objM10817constructorimpl;
    }

    private final CoroutineScope getScope() {
        return (CoroutineScope) scope$delegate.getValue();
    }

    public static Object getScreenshotRect(Context context) {
        Display defaultDisplay;
        boolean z = Settings.Secure.getIntForUser(context.getContentResolver(), "one_handed_mode_activated", 0, -2) == 1;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = context.getSystemService("window");
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getRealMetrics(displayMetrics);
        }
        return new Rect(0, z ? displayMetrics.heightPixels / 2 : 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x015d A[Catch: all -> 0x00e8, TryCatch #4 {all -> 0x00e8, blocks: (B:33:0x00dd, B:42:0x013a, B:44:0x015d, B:48:0x0163, B:50:0x0166, B:51:0x0171, B:53:0x017a, B:55:0x019e, B:57:0x01a5, B:59:0x01b1, B:61:0x01b7, B:93:0x0263, B:94:0x026a), top: B:116:0x00dd }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x017a A[Catch: all -> 0x00e8, TryCatch #4 {all -> 0x00e8, blocks: (B:33:0x00dd, B:42:0x013a, B:44:0x015d, B:48:0x0163, B:50:0x0166, B:51:0x0171, B:53:0x017a, B:55:0x019e, B:57:0x01a5, B:59:0x01b1, B:61:0x01b7, B:93:0x0263, B:94:0x026a), top: B:116:0x00dd }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0210 A[Catch: all -> 0x0256, TRY_LEAVE, TryCatch #3 {all -> 0x0256, blocks: (B:91:0x025e, B:77:0x0208, B:79:0x0210), top: B:114:0x0208 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0263 A[Catch: all -> 0x00e8, TRY_ENTER, TryCatch #4 {all -> 0x00e8, blocks: (B:33:0x00dd, B:42:0x013a, B:44:0x015d, B:48:0x0163, B:50:0x0166, B:51:0x0171, B:53:0x017a, B:55:0x019e, B:57:0x01a5, B:59:0x01b1, B:61:0x01b7, B:93:0x0263, B:94:0x026a), top: B:116:0x00dd }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object capture(android.content.Context r20, java.lang.String r21, com.oplusos.systemui.common.blurability.screenshot.CaptureParams r22, kotlin.coroutines.jvm.internal.ContinuationImpl r23) {
        /*
            Method dump skipped, instructions count: 728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.common.blurability.screenshot.OplusScreenshotHelper.capture(android.content.Context, java.lang.String, com.oplusos.systemui.common.blurability.screenshot.CaptureParams, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void needCheckPureBlack(long j) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0.m(j, "[needCheckPureBlack] ", " ms", "OplusScreenshotHelper-->"));
        }
        Job job = resetPureBlackJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        resetPureBlackJob = null;
        needCheckPureBlack = true;
        resetPureBlackJob = BuildersKt.launch$default(getScope(), null, null, new OplusScreenshotHelper$scheduleReset$1(j, null), 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00f6, code lost:
    
        if (r15 == r1) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x014c, code lost:
    
        if (r14.onFinished(r15, r0) != r1) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object start(android.content.Context r11, java.lang.String r12, com.oplusos.systemui.common.blurability.screenshot.CaptureParams r13, com.oplusos.systemui.common.blurability.screenshot.ScreenshotsCallback r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.common.blurability.screenshot.OplusScreenshotHelper.start(android.content.Context, java.lang.String, com.oplusos.systemui.common.blurability.screenshot.CaptureParams, com.oplusos.systemui.common.blurability.screenshot.ScreenshotsCallback, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
