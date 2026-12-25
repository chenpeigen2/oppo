package com.android.wm.shell.bubbles;

import android.annotation.Nullable;
import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Slog;
import android.window.IMultitaskingControllerCallback;
import android.window.IMultitaskingDelegate;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BubbleMultitaskingDelegate extends IMultitaskingDelegate.Stub {
    private static final boolean DEBUG = false;
    private static final String TAG = "BubbleMultitaskingDelegate";
    private final ShellExecutor mBgExecutor;
    private final BubbleData mBubbleData;
    private final BubbleController mController;
    private IMultitaskingControllerCallback mControllerCallback;
    private int mCurrentUserId;
    private final ShellExecutor mMainExecutor;

    @SuppressLint({"MissingPermission"})
    public BubbleMultitaskingDelegate(BubbleController bubbleController, BubbleData bubbleData, int i) {
        this.mController = bubbleController;
        this.mMainExecutor = bubbleController.getMainExecutor();
        this.mBgExecutor = bubbleController.getBackgroundExecutor();
        this.mBubbleData = bubbleData;
        this.mCurrentUserId = i;
    }

    @Nullable
    private Bubble getBubbleWithToken(IBinder iBinder) {
        for (Bubble bubble : this.mBubbleData.getBubbles()) {
            if (iBinder == bubble.getClientToken()) {
                return bubble;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createBubble$0(IBinder iBinder, Intent intent, boolean z) {
        if (getBubbleWithToken(iBinder) != null) {
            Slog.e(TAG, "Skip creating bubble - found one with the same token.");
            return;
        }
        Bubble bubbleCreateClientControlledAppBubble = Bubble.createClientControlledAppBubble(intent, new UserHandle(this.mCurrentUserId), (Icon) null, iBinder);
        BubbleController bubbleController = this.mController;
        if (z) {
            bubbleController.inflateAndAdd(bubbleCreateClientControlledAppBubble, false, false);
        } else {
            bubbleController.expandStackAndSelectAppBubble(bubbleCreateClientControlledAppBubble);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createPendingIntentBubble$1(IBinder iBinder, PendingIntent pendingIntent, boolean z) {
        if (getBubbleWithToken(iBinder) != null) {
            Slog.e(TAG, "Skip creating bubble - found one with the same token.");
            return;
        }
        Bubble bubbleCreateClientControlledAppBubble = Bubble.createClientControlledAppBubble(pendingIntent, new UserHandle(this.mCurrentUserId), (Icon) null, iBinder);
        BubbleController bubbleController = this.mController;
        if (z) {
            bubbleController.inflateAndAdd(bubbleCreateClientControlledAppBubble, false, false);
        } else {
            bubbleController.expandStackAndSelectAppBubble(bubbleCreateClientControlledAppBubble);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBubbleRemoved$5(IBinder iBinder, int i) {
        IMultitaskingControllerCallback iMultitaskingControllerCallback = this.mControllerCallback;
        if (iMultitaskingControllerCallback != null) {
            try {
                iMultitaskingControllerCallback.onBubbleRemoved(iBinder);
            } catch (RemoteException e) {
                Slog.e(TAG, "Error reporting bubble removal, reason: " + i, e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeBubble$4(IBinder iBinder) {
        Bubble bubbleWithToken = getBubbleWithToken(iBinder);
        if (bubbleWithToken == null) {
            Slog.e(TAG, "Skip removing bubble - none found for the token.");
        } else {
            this.mController.removeBubble(bubbleWithToken.getKey(), 7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateBubbleMessage$3(IBinder iBinder, String str) {
        Bubble bubbleWithToken = getBubbleWithToken(iBinder);
        if (bubbleWithToken == null) {
            Slog.e(TAG, "Skip updating bubble message - none found for the token.");
            return;
        }
        Bubble.FlyoutMessage flyoutMessage = bubbleWithToken.getFlyoutMessage();
        if (flyoutMessage == null) {
            flyoutMessage = new Bubble.FlyoutMessage();
            bubbleWithToken.setFlyoutMessage(flyoutMessage);
        }
        flyoutMessage.message = str;
        bubbleWithToken.setTextChangedForTest(true);
        bubbleWithToken.setSuppressNotification(false);
        bubbleWithToken.disable(2);
        this.mBubbleData.notificationEntryUpdated(bubbleWithToken, TextUtils.isEmpty(str), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateBubbleState$2(IBinder iBinder, boolean z) {
        if (getBubbleWithToken(iBinder) == null) {
            Slog.e(TAG, "Skip updating bubble state - none found for the token.");
        } else if (z) {
            this.mController.collapseStack();
        } else {
            this.mController.expandStackAndSelectAppBubble(getBubbleWithToken(iBinder));
        }
    }

    public void createBubble(IBinder iBinder, Intent intent, boolean z) {
        Objects.requireNonNull(iBinder);
        Objects.requireNonNull(intent.getComponent());
        Intent intent2 = new Intent(intent);
        intent2.setPackage(intent.getComponent().getPackageName());
        intent2.setFlags(270532608);
        ShellExecutor shellExecutor = this.mMainExecutor;
        BubbleMultitaskingDelegate$$ExternalSyntheticLambda3 bubbleMultitaskingDelegate$$ExternalSyntheticLambda3 = new BubbleMultitaskingDelegate$$ExternalSyntheticLambda3(0);
        bubbleMultitaskingDelegate$$ExternalSyntheticLambda3.f$0 = this;
        bubbleMultitaskingDelegate$$ExternalSyntheticLambda3.f$1 = iBinder;
        bubbleMultitaskingDelegate$$ExternalSyntheticLambda3.f$2 = intent2;
        bubbleMultitaskingDelegate$$ExternalSyntheticLambda3.f$3 = z;
        VarHandle.storeStoreFence();
        shellExecutor.execute(bubbleMultitaskingDelegate$$ExternalSyntheticLambda3);
    }

    public void createPendingIntentBubble(IBinder iBinder, PendingIntent pendingIntent, boolean z) {
        Objects.requireNonNull(iBinder);
        Objects.requireNonNull(pendingIntent.getIntent().getComponent());
        ShellExecutor shellExecutor = this.mMainExecutor;
        BubbleMultitaskingDelegate$$ExternalSyntheticLambda3 bubbleMultitaskingDelegate$$ExternalSyntheticLambda3 = new BubbleMultitaskingDelegate$$ExternalSyntheticLambda3(1);
        bubbleMultitaskingDelegate$$ExternalSyntheticLambda3.f$0 = this;
        bubbleMultitaskingDelegate$$ExternalSyntheticLambda3.f$1 = iBinder;
        bubbleMultitaskingDelegate$$ExternalSyntheticLambda3.f$2 = pendingIntent;
        bubbleMultitaskingDelegate$$ExternalSyntheticLambda3.f$3 = z;
        VarHandle.storeStoreFence();
        shellExecutor.execute(bubbleMultitaskingDelegate$$ExternalSyntheticLambda3);
    }

    public void onBubbleRemoved(IBinder iBinder, int i) {
        ShellExecutor shellExecutor = this.mBgExecutor;
        BubbleMultitaskingDelegate$$ExternalSyntheticLambda1 bubbleMultitaskingDelegate$$ExternalSyntheticLambda1 = new BubbleMultitaskingDelegate$$ExternalSyntheticLambda1();
        bubbleMultitaskingDelegate$$ExternalSyntheticLambda1.f$0 = this;
        bubbleMultitaskingDelegate$$ExternalSyntheticLambda1.f$1 = iBinder;
        bubbleMultitaskingDelegate$$ExternalSyntheticLambda1.f$2 = i;
        VarHandle.storeStoreFence();
        shellExecutor.execute(bubbleMultitaskingDelegate$$ExternalSyntheticLambda1);
    }

    public void removeBubble(IBinder iBinder) {
        Objects.requireNonNull(iBinder);
        ShellExecutor shellExecutor = this.mMainExecutor;
        BubbleMultitaskingDelegate$$ExternalSyntheticLambda2 bubbleMultitaskingDelegate$$ExternalSyntheticLambda2 = new BubbleMultitaskingDelegate$$ExternalSyntheticLambda2();
        bubbleMultitaskingDelegate$$ExternalSyntheticLambda2.f$0 = this;
        bubbleMultitaskingDelegate$$ExternalSyntheticLambda2.f$1 = iBinder;
        VarHandle.storeStoreFence();
        shellExecutor.execute(bubbleMultitaskingDelegate$$ExternalSyntheticLambda2);
    }

    public void setControllerCallback(IMultitaskingControllerCallback iMultitaskingControllerCallback) {
        this.mControllerCallback = iMultitaskingControllerCallback;
    }

    public void setCurrentUserId(int i) {
        this.mCurrentUserId = i;
    }

    public void updateBubbleMessage(IBinder iBinder, String str) {
        Objects.requireNonNull(iBinder);
        ShellExecutor shellExecutor = this.mMainExecutor;
        BubbleMultitaskingDelegate$$ExternalSyntheticLambda5 bubbleMultitaskingDelegate$$ExternalSyntheticLambda5 = new BubbleMultitaskingDelegate$$ExternalSyntheticLambda5();
        bubbleMultitaskingDelegate$$ExternalSyntheticLambda5.f$0 = this;
        bubbleMultitaskingDelegate$$ExternalSyntheticLambda5.f$1 = iBinder;
        bubbleMultitaskingDelegate$$ExternalSyntheticLambda5.f$2 = str;
        VarHandle.storeStoreFence();
        shellExecutor.execute(bubbleMultitaskingDelegate$$ExternalSyntheticLambda5);
    }

    public void updateBubbleState(IBinder iBinder, boolean z) {
        Objects.requireNonNull(iBinder);
        ShellExecutor shellExecutor = this.mMainExecutor;
        BubbleMultitaskingDelegate$$ExternalSyntheticLambda0 bubbleMultitaskingDelegate$$ExternalSyntheticLambda0 = new BubbleMultitaskingDelegate$$ExternalSyntheticLambda0();
        bubbleMultitaskingDelegate$$ExternalSyntheticLambda0.f$0 = this;
        bubbleMultitaskingDelegate$$ExternalSyntheticLambda0.f$1 = iBinder;
        bubbleMultitaskingDelegate$$ExternalSyntheticLambda0.f$2 = z;
        VarHandle.storeStoreFence();
        shellExecutor.execute(bubbleMultitaskingDelegate$$ExternalSyntheticLambda0);
    }
}
