package com.oplus.systemui.notification.interruption.fullscreenbanner;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.ImageButton;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;
import com.oplus.systemui.notification.interruption.fullscreenbanner.view.FullScreenBanner;
import com.oplus.systemui.notification.interruption.fullscreenbanner.view.RemoteEditText;
import com.oplus.systemui.statusbar.notification.util.OpNotificationUtils;
import com.oplus.systemui.util.NotificationUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FullScreenBannerHelper$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FullScreenBannerHelper f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ FullScreenBannerHelper$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                FullScreenBannerHelper fullScreenBannerHelper = this.f$0;
                Context context = (Context) this.f$1;
                RemoteInput remoteInput = (RemoteInput) this.f$2;
                FullScreenBanner fullScreenBanner = fullScreenBannerHelper.mFullScreenBanner;
                if (context == null) {
                    fullScreenBanner.getClass();
                } else {
                    fullScreenBanner.mTopBtnLayout.setVisibility(8);
                    fullScreenBanner.mBottomBtnLayout.setVisibility(8);
                    fullScreenBanner.mReplyLayout.setVisibility(0);
                    Resources resources = context.getResources();
                    String packageName = context.getPackageName();
                    ImageButton imageButton = (ImageButton) fullScreenBanner.findViewById(resources.getIdentifier("send_button", PictorialAppInfo.ID, packageName));
                    RemoteEditText remoteEditText = (RemoteEditText) fullScreenBanner.findViewById(resources.getIdentifier("reply_edit", PictorialAppInfo.ID, packageName));
                    fullScreenBanner.mReplyEditText = remoteEditText;
                    remoteEditText.setHint(remoteInput.getLabel());
                    imageButton.setEnabled(false);
                    fullScreenBanner.mReplyEditText.setFullScreenBannerHelper(fullScreenBanner.mBannerHelper);
                    RemoteEditText remoteEditText2 = fullScreenBanner.mReplyEditText;
                    remoteEditText2.setInnerFocusable(true);
                    if (remoteEditText2.mInputMethodManager != null) {
                        RemoteEditText.AnonymousClass1 anonymousClass1 = new RemoteEditText.AnonymousClass1(1);
                        anonymousClass1.this$0 = remoteEditText2;
                        VarHandle.storeStoreFence();
                        remoteEditText2.post(anonymousClass1);
                    }
                    RemoteEditText remoteEditText3 = fullScreenBanner.mReplyEditText;
                    FullScreenBanner.AnonymousClass4 anonymousClass4 = new FullScreenBanner.AnonymousClass4();
                    anonymousClass4.this$0 = fullScreenBanner;
                    anonymousClass4.val$btn = imageButton;
                    VarHandle.storeStoreFence();
                    remoteEditText3.addTextChangedListener(anonymousClass4);
                    RemoteEditText remoteEditText4 = fullScreenBanner.mReplyEditText;
                    FullScreenBanner.AnonymousClass1 anonymousClass12 = new FullScreenBanner.AnonymousClass1();
                    anonymousClass12.this$0 = fullScreenBanner;
                    VarHandle.storeStoreFence();
                    remoteEditText4.setOnEditorActionListener(anonymousClass12);
                    FullScreenBanner.AnonymousClass2 anonymousClass2 = new FullScreenBanner.AnonymousClass2(0);
                    anonymousClass2.this$0 = fullScreenBanner;
                    VarHandle.storeStoreFence();
                    imageButton.setOnClickListener(anonymousClass2);
                    FullScreenBanner.AnonymousClass3 anonymousClass3 = new FullScreenBanner.AnonymousClass3();
                    anonymousClass3.this$0 = fullScreenBanner;
                    VarHandle.storeStoreFence();
                    fullScreenBanner.post(anonymousClass3);
                }
                fullScreenBannerHelper.mBannerOperator = "3";
                fullScreenBannerHelper.updateFullBanner(context, true);
                fullScreenBannerHelper.mHandler.removeMessages(0);
                break;
            default:
                FullScreenBannerHelper fullScreenBannerHelper2 = this.f$0;
                Notification.Action action = (Notification.Action) this.f$1;
                NotificationEntry notificationEntry = (NotificationEntry) this.f$2;
                Interpolator interpolator = FullScreenBannerHelper.INTERPOLATOR_BANNER_MOVE;
                if (action.actionIntent == null) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "FULL_SCREEN_BANNER-->action.actionIntent is null");
                        break;
                    }
                } else {
                    fullScreenBannerHelper2.mBannerOperator = "3";
                    try {
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "FULL_SCREEN_BANNER-->Notification click handler invoked for intent: " + action.actionIntent.getIntent());
                        }
                        if (!(OpNotificationUtils.getSupportZoomBundle(fullScreenBannerHelper2.mContext, notificationEntry, action.actionIntent, false, false) != null)) {
                            NotificationUtil.sendPendingIntent((view == null || view.getDisplay() == null) ? 0 : view.getDisplay().getDisplayId(), action.actionIntent, true);
                            FullScreenBannerHelper$$ExternalSyntheticLambda9 fullScreenBannerHelper$$ExternalSyntheticLambda9 = new FullScreenBannerHelper$$ExternalSyntheticLambda9();
                            fullScreenBannerHelper$$ExternalSyntheticLambda9.f$0 = fullScreenBannerHelper2;
                            VarHandle.storeStoreFence();
                            fullScreenBannerHelper2.hideBanner(fullScreenBannerHelper$$ExternalSyntheticLambda9);
                            break;
                        } else {
                            fullScreenBannerHelper2.hideBanner(new Runnable[0]);
                            fullScreenBannerHelper2.pipReply(notificationEntry.getSbn(), action.actionIntent);
                            break;
                        }
                    } catch (PendingIntent.CanceledException e) {
                        LogUtil.e(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "FULL_SCREEN_BANNER-->Sending contentIntent failed: " + e.getMessage(), e);
                        return;
                    }
                }
                break;
        }
    }
}
