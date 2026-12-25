package com.oplus.systemui.aod.utils;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.TextView;
import com.android.systemui.DependencyEx;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodRefreshRateTextViewController {
    public static final Companion Companion = new Companion();
    public static final String TAG = "AodRefreshRateTextViewController";
    private final Context context;
    public long dreamingDrawCount;
    public long dreamingStartTimeStamp;
    private TextView infoView;
    private final ViewTreeObserver.OnDrawListener onDrawListener;
    private Runnable showFPSInfoRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.utils.AodRefreshRateTextViewController$updateRefreshRateInfo$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ NotificationShadeWindowView $v;
        public /* synthetic */ AodRefreshRateTextViewController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            AodRefreshRateTextViewController aodRefreshRateTextViewController = this.this$0;
            aodRefreshRateTextViewController.dreamingDrawCount = 0L;
            aodRefreshRateTextViewController.dreamingStartTimeStamp = SystemClock.elapsedRealtime();
            this.this$0.updateView(true);
            this.$v.getViewTreeObserver().addOnDrawListener(this.this$0.onDrawListener);
        }
    }

    public AodRefreshRateTextViewController(Context context) {
        this.context = context;
        AodRefreshRateTextViewController$onDrawListener$1 aodRefreshRateTextViewController$onDrawListener$1 = new AodRefreshRateTextViewController$onDrawListener$1();
        aodRefreshRateTextViewController$onDrawListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onDrawListener = aodRefreshRateTextViewController$onDrawListener$1;
    }

    public final Context getContext() {
        return this.context;
    }

    public final void updateRefreshRateInfo(boolean z) {
        NotificationShadeWindowView notificationShadeWindowView;
        KeyguardFeatureOption.INSTANCE.getClass();
        Log.d(TAG, "isDreamingStart = " + z + "isDebug = " + KeyguardFeatureOption.isDebugRefreshRate());
        if (KeyguardFeatureOption.isDebugRefreshRate() && (notificationShadeWindowView = ((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).getNotificationShadeWindowView()) != null) {
            notificationShadeWindowView.removeCallbacks(this.showFPSInfoRunnable);
            if (!z) {
                this.dreamingDrawCount = 0L;
                this.dreamingStartTimeStamp = 0L;
                updateView(false);
                notificationShadeWindowView.getViewTreeObserver().removeOnDrawListener(this.onDrawListener);
                return;
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.$v = notificationShadeWindowView;
            VarHandle.storeStoreFence();
            this.showFPSInfoRunnable = anonymousClass1;
            notificationShadeWindowView.postDelayed(anonymousClass1, 5000L);
        }
    }

    public final void updateView(boolean z) {
        if (this.infoView == null) {
            TextView textView = new TextView(this.context);
            this.infoView = textView;
            textView.setTextSize(20.0f);
            TextView textView2 = this.infoView;
            textView2.getClass();
            textView2.setBackgroundColor(0);
            TextView textView3 = this.infoView;
            textView3.getClass();
            textView3.setTextColor(-65536);
            TextView textView4 = this.infoView;
            textView4.getClass();
            textView4.setGravity(48);
        }
        WindowManager windowManager = (WindowManager) this.context.getSystemService(WindowManager.class);
        if (windowManager != null) {
            TextView textView5 = this.infoView;
            if (!z) {
                textView5.getClass();
                if (textView5.isAttachedToWindow()) {
                    windowManager.removeViewImmediate(this.infoView);
                    return;
                }
                return;
            }
            textView5.getClass();
            if (textView5.isAttachedToWindow()) {
                return;
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(300, 100);
            layoutParams.type = 2020;
            layoutParams.format = -2;
            layoutParams.flags |= 24;
            windowManager.addView(this.infoView, layoutParams);
        }
    }
}
