package com.android.systemui.keyguard;

import android.annotation.Nullable;
import android.content.res.ColorStateList;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger;
import com.android.systemui.Dumpable;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.phone.KeyguardIndicationTextView;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardIndicationRotateTextViewController extends ViewController implements Dumpable {
    public int mCurrIndicationType;
    public CharSequence mCurrMessage;
    public DelayableExecutor mExecutor;
    public Map mIndicationMessages;
    public List mIndicationQueue;
    public ColorStateList mInitialTextColorState;
    public boolean mIsDozing;
    public long mLastIndicationSwitch;
    public KeyguardLogger mLogger;
    public float mMaxAlpha;

    @Nullable
    ShowNextIndication mShowNextIndicationRunnable;
    public StatusBarStateController mStatusBarStateController;
    public AnonymousClass1 mStatusBarStateListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.KeyguardIndicationRotateTextViewController$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements StatusBarStateController.StateListener {
        public /* synthetic */ KeyguardIndicationRotateTextViewController this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozeAmountChanged(float f, float f2) {
            KeyguardIndicationRotateTextViewController keyguardIndicationRotateTextViewController = this.this$0;
            ((KeyguardIndicationTextView) keyguardIndicationRotateTextViewController.mView).setAlpha((1.0f - f) * keyguardIndicationRotateTextViewController.mMaxAlpha);
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozingChanged(boolean z) {
            KeyguardIndicationRotateTextViewController keyguardIndicationRotateTextViewController = this.this$0;
            if (z == keyguardIndicationRotateTextViewController.mIsDozing) {
                return;
            }
            keyguardIndicationRotateTextViewController.mIsDozing = z;
            if (z) {
                keyguardIndicationRotateTextViewController.showIndication(-1);
            } else if (((ArrayList) keyguardIndicationRotateTextViewController.mIndicationQueue).size() > 0) {
                keyguardIndicationRotateTextViewController.showIndication(((Integer) ((ArrayList) keyguardIndicationRotateTextViewController.mIndicationQueue).get(0)).intValue());
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class ShowNextIndication {
        public ExecutorImpl.ExecutionToken mCancelDelayedRunnable;
        public KeyguardIndicationRotateTextViewController$ShowNextIndication$$ExternalSyntheticLambda0 mShowIndicationRunnable;
        public /* synthetic */ KeyguardIndicationRotateTextViewController this$0;
    }

    public static String indicationTypeToString(int i) {
        switch (i) {
            case -1:
                return PersonalityData.NONE_LIVE_CLOCK;
            case 0:
                return "owner_info";
            case 1:
                return "disclosure";
            case 2:
                return "logout";
            case 3:
                return "battery";
            case 4:
                return "alignment";
            case 5:
                return "transient";
            case 6:
                return "trust";
            case 7:
                return "persistent_unlock_message";
            case 8:
                return "user_locked";
            case 9:
            default:
                return ActionsConstraints$$ExternalSyntheticOutline0.m(i, "unknown[", "]");
            case 10:
                return "reverse_charging";
            case 11:
                return "biometric_message";
            case 12:
                return "biometric_message_followup";
            case 13:
                return "is_dismissible";
            case 14:
                return "adaptive_auth";
            case 15:
                return "watch_disconnected";
            case 16:
                return "secure_lock_device";
            case 17:
                return "click_to_unlock_hint";
            case 18:
                return "key_to_unlock_hint";
            case 19:
                return "enter_to_unlock_hint";
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void destroy() {
        super.destroy();
        onViewDetached();
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("KeyguardIndicationRotatingTextViewController:", "    currentTextViewMessage=", printWriter);
        sbM.append((Object) ((KeyguardIndicationTextView) this.mView).getText());
        printWriter.println(sbM.toString());
        printWriter.println("    currentStoredMessage=" + ((Object) ((KeyguardIndicationTextView) this.mView).getMessage()));
        StringBuilder sbM2 = OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("    dozing:"), this.mIsDozing, printWriter, "    queue:");
        sbM2.append(this.mIndicationQueue);
        printWriter.println(sbM2.toString());
        printWriter.println("    showNextIndicationRunnable:" + this.mShowNextIndicationRunnable);
        if (this.mIndicationMessages.keySet().size() > 0) {
            printWriter.println("    All messages:");
            for (Integer num : this.mIndicationMessages.keySet()) {
                StringBuilder sbM3 = ListPopupWindow$$ExternalSyntheticOutline0.m(num.intValue(), "        type=", " ");
                sbM3.append(this.mIndicationMessages.get(num));
                printWriter.println(sbM3.toString());
            }
        }
    }

    public final void hideIndication(int i) {
        if (!this.mIndicationMessages.containsKey(Integer.valueOf(i)) || TextUtils.isEmpty(((KeyguardIndication) this.mIndicationMessages.get(Integer.valueOf(i))).getMessage())) {
            return;
        }
        updateIndication(i, null, true);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.mStatusBarStateController.addCallback(this.mStatusBarStateListener);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mStatusBarStateController.removeCallback(this.mStatusBarStateListener);
        ShowNextIndication showNextIndication = this.mShowNextIndicationRunnable;
        if (showNextIndication != null) {
            ExecutorImpl.ExecutionToken executionToken = showNextIndication.mCancelDelayedRunnable;
            if (executionToken != null) {
                executionToken.run();
                showNextIndication.mCancelDelayedRunnable = null;
            }
            this.mShowNextIndicationRunnable = null;
        }
    }

    public final void scheduleShowNextIndication(long j) {
        ShowNextIndication showNextIndication = this.mShowNextIndicationRunnable;
        if (showNextIndication != null) {
            ExecutorImpl.ExecutionToken executionToken = showNextIndication.mCancelDelayedRunnable;
            if (executionToken != null) {
                executionToken.run();
                showNextIndication.mCancelDelayedRunnable = null;
            }
            this.mShowNextIndicationRunnable = null;
        }
        View view = this.mView;
        if (view != null && ((KeyguardIndicationTextView) view).getVisibility() == 8) {
            KgdLogUtil.i("KgIndicationRotatingCtrl", "mview is gone return");
            return;
        }
        ShowNextIndication showNextIndication2 = new ShowNextIndication();
        showNextIndication2.this$0 = this;
        KeyguardIndicationRotateTextViewController$ShowNextIndication$$ExternalSyntheticLambda0 keyguardIndicationRotateTextViewController$ShowNextIndication$$ExternalSyntheticLambda0 = new KeyguardIndicationRotateTextViewController$ShowNextIndication$$ExternalSyntheticLambda0();
        keyguardIndicationRotateTextViewController$ShowNextIndication$$ExternalSyntheticLambda0.f$0 = showNextIndication2;
        VarHandle.storeStoreFence();
        showNextIndication2.mShowIndicationRunnable = keyguardIndicationRotateTextViewController$ShowNextIndication$$ExternalSyntheticLambda0;
        showNextIndication2.mCancelDelayedRunnable = this.mExecutor.executeDelayed(keyguardIndicationRotateTextViewController$ShowNextIndication$$ExternalSyntheticLambda0, j);
        VarHandle.storeStoreFence();
        this.mShowNextIndicationRunnable = showNextIndication2;
    }

    public final void showIndication(int i) {
        CharSequence message;
        if (i == 1 || i == 0 || i == 2) {
            ((KeyguardIndicationTextView) this.mView).setVisibility(0);
        } else {
            ((KeyguardIndicationTextView) this.mView).setVisibility(8);
        }
        ShowNextIndication showNextIndication = this.mShowNextIndicationRunnable;
        if (showNextIndication != null) {
            ExecutorImpl.ExecutionToken executionToken = showNextIndication.mCancelDelayedRunnable;
            if (executionToken != null) {
                executionToken.run();
                showNextIndication.mCancelDelayedRunnable = null;
            }
            this.mShowNextIndicationRunnable = null;
        }
        CharSequence charSequence = this.mCurrMessage;
        int i2 = this.mCurrIndicationType;
        this.mCurrIndicationType = i;
        this.mCurrMessage = this.mIndicationMessages.get(Integer.valueOf(i)) != null ? ((KeyguardIndication) this.mIndicationMessages.get(Integer.valueOf(i))).getMessage() : null;
        List list = this.mIndicationQueue;
        KeyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0 keyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0 = new KeyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0(2);
        keyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        ((ArrayList) list).removeIf(keyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0);
        if (this.mCurrIndicationType != -1) {
            this.mIndicationQueue.add(Integer.valueOf(i));
        }
        this.mLastIndicationSwitch = SystemClock.uptimeMillis();
        if (!TextUtils.equals(charSequence, this.mCurrMessage) || i2 != this.mCurrIndicationType) {
            KeyguardLogger keyguardLogger = this.mLogger;
            CharSequence charSequence2 = this.mCurrMessage;
            keyguardLogger.logKeyguardSwitchIndication(i, charSequence2 != null ? charSequence2.toString() : null);
            KeyguardIndicationTextView keyguardIndicationTextView = (KeyguardIndicationTextView) this.mView;
            KeyguardIndication keyguardIndication = (KeyguardIndication) this.mIndicationMessages.get(Integer.valueOf(i));
            if (keyguardIndication == null) {
                message = null;
            } else {
                keyguardIndicationTextView.getClass();
                message = keyguardIndication.getMessage();
            }
            keyguardIndicationTextView.switchIndication(message, keyguardIndication, null);
        }
        if (this.mCurrIndicationType == -1 || ((ArrayList) this.mIndicationQueue).size() <= 1) {
            return;
        }
        KeyguardIndication keyguardIndication2 = (KeyguardIndication) this.mIndicationMessages.get(Integer.valueOf(i));
        scheduleShowNextIndication(Math.max((keyguardIndication2 == null || keyguardIndication2.getMinVisibilityMillis() == null) ? 0L : keyguardIndication2.getMinVisibilityMillis().longValue(), 3500L));
    }

    public final void updateIndication(int i, KeyguardIndication keyguardIndication, boolean z) {
        if (i == 10) {
            return;
        }
        KeyguardIndication keyguardIndication2 = (KeyguardIndication) this.mIndicationMessages.get(Integer.valueOf(this.mCurrIndicationType));
        long jLongValue = 0;
        long jLongValue2 = (keyguardIndication2 == null || keyguardIndication2.getMinVisibilityMillis() == null) ? 0L : keyguardIndication2.getMinVisibilityMillis().longValue();
        boolean z2 = (keyguardIndication == null || TextUtils.isEmpty(keyguardIndication.getMessage())) ? false : true;
        if (z2) {
            if (!this.mIndicationQueue.contains(Integer.valueOf(i))) {
                this.mIndicationQueue.add(Integer.valueOf(i));
            }
            this.mIndicationMessages.put(Integer.valueOf(i), keyguardIndication);
        } else {
            this.mIndicationMessages.remove(Integer.valueOf(i));
            List list = this.mIndicationQueue;
            KeyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0 keyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0 = new KeyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0(0);
            keyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0.f$0 = i;
            VarHandle.storeStoreFence();
            ((ArrayList) list).removeIf(keyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0);
        }
        if (this.mIsDozing) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - this.mLastIndicationSwitch;
        boolean z3 = jUptimeMillis >= jLongValue2;
        int i2 = this.mCurrIndicationType;
        if (!z2) {
            if (i2 == i && !z2 && z) {
                ShowNextIndication showNextIndication = this.mShowNextIndicationRunnable;
                if (showNextIndication == null) {
                    showIndication(-1);
                    return;
                }
                ExecutorImpl.ExecutionToken executionToken = showNextIndication.mCancelDelayedRunnable;
                if (executionToken != null) {
                    executionToken.run();
                    showNextIndication.mCancelDelayedRunnable = null;
                }
                showNextIndication.mShowIndicationRunnable.run();
                return;
            }
            return;
        }
        if (i2 == -1 || i2 == i) {
            showIndication(i);
            return;
        }
        if (z) {
            if (z3) {
                showIndication(i);
                return;
            }
            List list2 = this.mIndicationQueue;
            KeyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0 keyguardIndicationRotateTextViewController$$ExternalSyntheticLambda02 = new KeyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0(1);
            keyguardIndicationRotateTextViewController$$ExternalSyntheticLambda02.f$0 = i;
            VarHandle.storeStoreFence();
            ((ArrayList) list2).removeIf(keyguardIndicationRotateTextViewController$$ExternalSyntheticLambda02);
            this.mIndicationQueue.add(0, Integer.valueOf(i));
            scheduleShowNextIndication(jLongValue2 - jUptimeMillis);
            return;
        }
        if (this.mShowNextIndicationRunnable != null) {
            return;
        }
        KeyguardIndication keyguardIndication3 = (KeyguardIndication) this.mIndicationMessages.get(Integer.valueOf(i));
        if (keyguardIndication3 != null && keyguardIndication3.getMinVisibilityMillis() != null) {
            jLongValue = keyguardIndication3.getMinVisibilityMillis().longValue();
        }
        long jMax = Math.max(jLongValue, 3500L);
        if (jUptimeMillis >= jMax) {
            showIndication(i);
        } else {
            scheduleShowNextIndication(jMax - jUptimeMillis);
        }
    }
}
