package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view;

import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class QuickLaunchToolTips extends TextView {
    public static final Companion Companion = new Companion();
    public static final String TAG = "QuickLaunchToolTips";
    private final Runnable cancelRunnable;
    private final ViewGroup parent;
    public volatile int showRetryCount;
    private final Runnable showRunnable;
    private String tipsText;
    private final COUIToolTips toolTips;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.QuickLaunchToolTips$cancel$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ QuickLaunchToolTips this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.getParent().removeCallbacks(this.this$0.showRunnable);
                    this.this$0.getParent().removeCallbacks(this.this$0.cancelRunnable);
                    this.this$0.getParent().post(this.this$0.cancelRunnable);
                    break;
                case 1:
                    if (this.this$0.toolTips.isShowing()) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "QuickLaunchToolTips-->dismiss tips");
                        }
                        this.this$0.toolTips.dismiss();
                        break;
                    }
                    break;
                default:
                    if (this.this$0.isAttachedToWindow() && this.this$0.getWidth() > 0 && this.this$0.getHeight() > 0) {
                        COUIToolTips cOUIToolTips = this.this$0.toolTips;
                        QuickLaunchToolTips quickLaunchToolTips = this.this$0;
                        if (!cOUIToolTips.isShowing()) {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("show tips=", quickLaunchToolTips.tipsText, "QuickLaunchToolTips-->", "SystemUi--Keyguard");
                            }
                            QuickLaunchToolTips$showRunnable$1$run$2$2 quickLaunchToolTips$showRunnable$1$run$2$2 = new QuickLaunchToolTips$showRunnable$1$run$2$2();
                            quickLaunchToolTips$showRunnable$1$run$2$2.this$0 = quickLaunchToolTips;
                            VarHandle.storeStoreFence();
                            cOUIToolTips.setOnDismissListener(quickLaunchToolTips$showRunnable$1$run$2$2);
                            cOUIToolTips.setContent(quickLaunchToolTips.tipsText);
                            cOUIToolTips.showWithDirection(quickLaunchToolTips, 4, true);
                            break;
                        }
                    } else {
                        int i = this.this$0.showRetryCount;
                        QuickLaunchToolTips quickLaunchToolTips2 = this.this$0;
                        if (i >= 3) {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                int width = quickLaunchToolTips2.getWidth();
                                int height = quickLaunchToolTips2.getHeight();
                                SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("QuickLaunchToolTips-->", "SystemUi--Keyguard", FloatList$$ExternalSyntheticOutline0.m("skip show tips because anchor not laid out, w=", width, height, ", h=", ", attached="), quickLaunchToolTips2.isAttachedToWindow());
                                break;
                            }
                        } else {
                            this.this$0.showRetryCount = quickLaunchToolTips2.showRetryCount + 1;
                            this.this$0.getParent().post(this);
                            break;
                        }
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.QuickLaunchToolTips$show$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC20291 implements Runnable {
        public /* synthetic */ String $text;
        public /* synthetic */ QuickLaunchToolTips this$0;

        @Override // java.lang.Runnable
        public final void run() {
            QuickLaunchToolTips quickLaunchToolTips = this.this$0;
            quickLaunchToolTips.setLayoutParams(quickLaunchToolTips.obtainLayoutParams());
            this.this$0.getParent().addView(this.this$0);
            this.this$0.tipsText = this.$text;
            this.this$0.showRetryCount = 0;
            this.this$0.getParent().removeCallbacks(this.this$0.showRunnable);
            this.this$0.getParent().removeCallbacks(this.this$0.cancelRunnable);
            this.this$0.getParent().post(this.this$0.showRunnable);
        }
    }

    public QuickLaunchToolTips(ViewGroup viewGroup) {
        super(viewGroup.getContext());
        this.parent = viewGroup;
        COUIToolTips cOUIToolTips = new COUIToolTips(getContext());
        this.toolTips = cOUIToolTips;
        cOUIToolTips.setDismissOnTouchOutside(false);
        setVisibility(4);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.showRunnable = anonymousClass1;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.cancelRunnable = anonymousClass12;
    }

    public final void cancel() {
        ViewGroup viewGroup = this.parent;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        viewGroup.post(anonymousClass1);
    }

    @Override // android.view.View
    public final ViewGroup getParent() {
        return this.parent;
    }

    public abstract ViewGroup.LayoutParams obtainLayoutParams();

    public final void show(String str) {
        if (TextUtils.isEmpty(str) || this.toolTips.isShowing()) {
            return;
        }
        ViewGroup viewGroup = this.parent;
        RunnableC20291 runnableC20291 = new RunnableC20291();
        runnableC20291.this$0 = this;
        runnableC20291.$text = str;
        VarHandle.storeStoreFence();
        viewGroup.post(runnableC20291);
    }

    public final void updateVisible(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("!toolTips.isShowing: ", "QuickLaunchToolTips-->", "SystemUi--Keyguard", !this.toolTips.isShowing());
        }
        if (this.toolTips.isShowing()) {
            COUIToolTips cOUIToolTips = this.toolTips;
            if (z) {
                View contentView = cOUIToolTips.getContentView();
                if (contentView != null) {
                    contentView.setVisibility(4);
                    return;
                }
                return;
            }
            View contentView2 = cOUIToolTips.getContentView();
            if (contentView2 != null) {
                contentView2.setVisibility(0);
            }
        }
    }
}
