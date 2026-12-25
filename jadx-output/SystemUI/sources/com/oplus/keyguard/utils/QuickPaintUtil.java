package com.oplus.keyguard.utils;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class QuickPaintUtil {
    private static final String ACTION_OPLUS_NOTE_QUICK_PAINT = "com.oplus.note.quick_paint";
    private static final String COLUMN_GESTURE_NOTE = "default_gesture_note";
    private static final String PKG_NAME_ONEPLUS_NOTE = "com.oneplus.note";
    private static final String PKG_NAME_OPPO_NOTE = "com.coloros.note";
    private static final String TAG = "QuickPaintUtil";
    public static final QuickPaintUtil INSTANCE = new QuickPaintUtil();
    public static final Uri URI_GESTURE_SCREEN_OFF = Uri.parse("content://com.oplus.gesture.ScreenOffGestureProvider");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.utils.QuickPaintUtil$setOnQuickPaintStateQueryFinished$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ Function1 $onFinished;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.keyguard.utils.QuickPaintUtil$setOnQuickPaintStateQueryFinished$1$1, reason: invalid class name and collision with other inner class name */
        public final class RunnableC06581 implements Runnable {
            public /* synthetic */ boolean $isQuickPaintEnabled;
            public /* synthetic */ Function1 $onFinished;

            @Override // java.lang.Runnable
            public final void run() {
                this.$onFinished.invoke(Boolean.valueOf(this.$isQuickPaintEnabled));
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean zIsQuickPaintEnabled = QuickPaintUtil.isQuickPaintEnabled(this.$context);
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            Function1 function1 = this.$onFinished;
            RunnableC06581 runnableC06581 = new RunnableC06581();
            runnableC06581.$onFinished = function1;
            runnableC06581.$isQuickPaintEnabled = zIsQuickPaintEnabled;
            VarHandle.storeStoreFence();
            companion.postOnMainThread(runnableC06581);
        }
    }

    public static final String getQuickPaintPackageName() {
        FlavorTwoFeatureOption.INSTANCE.getClass();
        return FlavorTwoFeatureOption.isFlavorTwoDeviceExp() ? PKG_NAME_ONEPLUS_NOTE : PKG_NAME_OPPO_NOTE;
    }

    public static final boolean isQuickPaintEnabled(Context context) {
        Object objM10817constructorimpl;
        Cursor cursorQuery;
        int columnIndex;
        try {
            cursorQuery = context.getContentResolver().query(URI_GESTURE_SCREEN_OFF, null, null, null, null);
            try {
            } finally {
            }
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (cursorQuery == null) {
            KgdLogUtil.i(TAG, "isQuickPaintEnabled cursor is null");
            CloseableKt.closeFinally(cursorQuery, null);
            return true;
        }
        if (!cursorQuery.moveToFirst() || (columnIndex = cursorQuery.getColumnIndex(COLUMN_GESTURE_NOTE)) == -1) {
            CloseableKt.closeFinally(cursorQuery, null);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                KgdLogUtil.e(TAG, "isQuickPaintEnabled get an exception = ", thM10818exceptionOrNullimpl);
            }
            return true;
        }
        int i = cursorQuery.getInt(columnIndex);
        KgdLogUtil.i(TAG, "isQuickPaintEnabled successful state=" + i);
        boolean z = i == 1;
        CloseableKt.closeFinally(cursorQuery, null);
        return z;
    }

    public static final void setOnQuickPaintStateQueryFinished(Context context, Function1 function1) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$context = context;
        anonymousClass1.$onFinished = function1;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(anonymousClass1);
    }

    public static final void startQuickPaint(Context context) {
        boolean z = ((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mSecure;
        boolean z2 = ((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mCanDismissLockScreen;
        boolean z3 = z && !z2;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("startQuickPaint, isSecure=", ", isLockScreenDismissible=", "QuickPaintUtil-->", z, z2));
        }
        Intent intent = new Intent(ACTION_OPLUS_NOTE_QUICK_PAINT);
        intent.setPackage(getQuickPaintPackageName());
        intent.addFlags(268435456);
        intent.addFlags(67108864);
        intent.addFlags(536870912);
        if (z3) {
            context.startActivityAsUser(intent, UserHandle.CURRENT);
        } else {
            ((ActivityStarter) DependencyEx.sDependency.getDependency(ActivityStarter.class)).startActivity(intent, false);
        }
    }
}
