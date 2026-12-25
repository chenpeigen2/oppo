package com.oplus.synergynotificationsdk;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.util.Base64;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.protobuf.StringValue;
import com.oplus.synergynotificationsdk.bean.CrossDeviceSynergyNotification;
import com.oplus.synergynotificationsdk.callback.INotificationIntentCallback;
import com.oplus.synergynotificationsdk.callback.UserTracker;
import com.oplus.synergynotificationsdk.contants.Constants;
import com.oplus.synergynotificationsdk.dbs.DataBusManager;
import com.oplus.synergynotificationsdk.dbs.DataBusManager$$ExternalSyntheticLambda4;
import com.oplus.synergynotificationsdk.dbs.DataBusMessage;
import com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl;
import com.oplus.synergynotificationsdk.util.LogUtil;
import com.oplus.synergynotificationsdk.util.SynergyNotificationUtils;
import com.oplus.systemui.notification.icdf.SynergyCallBackHelper;
import com.oplus.systemui.notification.icdf.SynergyCallBackHelper$implCallBack$1;
import com.oplus.systemui.notification.icdf.SynergyCallBackHelper$updateRanking$1;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$BigPictureStyleState;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$BigTextStyleState;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ContractedChild;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ExpandedChild;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$GroupState;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$HeaderView;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfAction;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfHybridNotification;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfNotification;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$InboxStyleState;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$MessagingStyleState;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$NotificationStyle;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ProgressState;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SynergyNotificationManager implements UserTracker {
    private static final String TAG = "SynergyNotificationManager";
    private static IcdfNotificationManagerImpl.CallBack callBack;
    private static INotificationIntentCallback notificationIntentCallback;
    private final SynergyNotificationManager$deleteNotificationInvoker$1 deleteNotificationInvoker;
    public Context mAppContext;
    private final SynergyNotificationManager$mPadAddNotificationInvoker$1 mPadAddNotificationInvoker;
    private final SynergyNotificationManager$mPcAddNotificationInvoker$1 mPcAddNotificationInvoker;
    private final SynergyNotificationManager$updateRankingInvoker$1 updateRankingInvoker;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new SynergyNotificationManager$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final IcdfNotificationManagerImpl.CallBack getCallBack() {
            return SynergyNotificationManager.callBack;
        }

        public final SynergyNotificationManager getInstance() {
            return (SynergyNotificationManager) SynergyNotificationManager.instance$delegate.getValue();
        }

        public final INotificationIntentCallback getNotificationIntentCallback() {
            return SynergyNotificationManager.notificationIntentCallback;
        }

        public final void setCallBack(IcdfNotificationManagerImpl.CallBack callBack) {
            SynergyNotificationManager.callBack = callBack;
        }

        public final void setNotificationIntentCallback(INotificationIntentCallback iNotificationIntentCallback) {
            SynergyNotificationManager.notificationIntentCallback = iNotificationIntentCallback;
        }
    }

    public SynergyNotificationManager() {
        SynergyNotificationManager$updateRankingInvoker$1 synergyNotificationManager$updateRankingInvoker$1 = new SynergyNotificationManager$updateRankingInvoker$1();
        synergyNotificationManager$updateRankingInvoker$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateRankingInvoker = synergyNotificationManager$updateRankingInvoker$1;
        SynergyNotificationManager$deleteNotificationInvoker$1 synergyNotificationManager$deleteNotificationInvoker$1 = new SynergyNotificationManager$deleteNotificationInvoker$1();
        synergyNotificationManager$deleteNotificationInvoker$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.deleteNotificationInvoker = synergyNotificationManager$deleteNotificationInvoker$1;
        SynergyNotificationManager$mPcAddNotificationInvoker$1 synergyNotificationManager$mPcAddNotificationInvoker$1 = new SynergyNotificationManager$mPcAddNotificationInvoker$1();
        synergyNotificationManager$mPcAddNotificationInvoker$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPcAddNotificationInvoker = synergyNotificationManager$mPcAddNotificationInvoker$1;
        SynergyNotificationManager$mPadAddNotificationInvoker$1 synergyNotificationManager$mPadAddNotificationInvoker$1 = new SynergyNotificationManager$mPadAddNotificationInvoker$1();
        synergyNotificationManager$mPadAddNotificationInvoker$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPadAddNotificationInvoker = synergyNotificationManager$mPadAddNotificationInvoker$1;
    }

    public static final void access$onAddNotification(SynergyNotificationManager synergyNotificationManager, String str, IcdfNotificationManagerOuterClass$IcdfNotification icdfNotificationManagerOuterClass$IcdfNotification) {
        String str2 = TAG;
        LogUtil.d(str2, "onAddNotification topicName".concat(str));
        StringValue pkgName = icdfNotificationManagerOuterClass$IcdfNotification.getPkgName();
        String value = pkgName != null ? pkgName.getValue() : null;
        if (value == null) {
            value = "";
        }
        if (Constants.INSTANCE.getNOTIFICATION_SYNC_PACKAGE_BLACKLIST().contains(value)) {
            LogUtil.d(str2, "onAddNotification skipped, blacklisted package: ".concat(value));
            return;
        }
        IcdfNotificationManagerOuterClass$HeaderView headerView = icdfNotificationManagerOuterClass$IcdfNotification.getHeaderView();
        CrossDeviceSynergyNotification.HeaderView headerView2 = new CrossDeviceSynergyNotification.HeaderView(headerView.getLabel().getValue(), headerView.getShowWhen().getValue(), headerView.getWhen().getValue(), Base64.encodeToString(headerView.getSmallIcon().getValue().toByteArray(), 0), headerView.getHeaderTextSecondary().getValue(), headerView.getHeaderText().getValue());
        IcdfNotificationManagerOuterClass$ContractedChild contractedChild = icdfNotificationManagerOuterClass$IcdfNotification.getContractedChild();
        IcdfNotificationManagerOuterClass$ProgressState progress = contractedChild.getProgress();
        CrossDeviceSynergyNotification.ContractedChild contractedChild2 = new CrossDeviceSynergyNotification.ContractedChild(contractedChild.getContractedTitle().getValue(), contractedChild.getContractedContent().getValue(), "", new CrossDeviceSynergyNotification.ProgressState(progress.getValue().getValue(), progress.getMax().getValue(), progress.getIndeterminate().getValue()));
        IcdfNotificationManagerOuterClass$ExpandedChild expandedChild = icdfNotificationManagerOuterClass$IcdfNotification.getExpandedChild();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < expandedChild.getActionsList().size(); i++) {
            IcdfNotificationManagerOuterClass$IcdfAction actions = expandedChild.getActions(i);
            arrayList.add(new CrossDeviceSynergyNotification.IcdfAction(actions.getNotificationKey().getValue(), actions.getActionId().getValue(), actions.getLabel().getValue(), "", actions.getSmartReply().getValue()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < expandedChild.getReplyContentList().size(); i2++) {
            arrayList2.add(expandedChild.getReplyContent(i2).getValue());
        }
        IcdfNotificationManagerOuterClass$NotificationStyle notificationStyle = expandedChild.getNotificationStyle();
        IcdfNotificationManagerOuterClass$BigPictureStyleState bigPictureStyleState = expandedChild.getBigPictureStyleState();
        CrossDeviceSynergyNotification.BigPictureStyleState bigPictureStyleState2 = new CrossDeviceSynergyNotification.BigPictureStyleState(bigPictureStyleState.getExpandedTitle().getValue(), bigPictureStyleState.getExpandedSummaryText().getValue(), "", "");
        IcdfNotificationManagerOuterClass$BigTextStyleState bigTextStyleState = expandedChild.getBigTextStyleState();
        CrossDeviceSynergyNotification.BigTextStyleState bigTextStyleState2 = new CrossDeviceSynergyNotification.BigTextStyleState(bigTextStyleState.getExpandedTitle().getValue(), bigTextStyleState.getExpandedSummaryText().getValue(), bigTextStyleState.getBitText().getValue());
        IcdfNotificationManagerOuterClass$InboxStyleState inboxStyleState = expandedChild.getInboxStyleState();
        ArrayList arrayList3 = new ArrayList();
        for (int i3 = 0; i3 < inboxStyleState.getInboxLinesCount(); i3++) {
            arrayList3.add(inboxStyleState.getInboxLines(i3).getValue());
        }
        CrossDeviceSynergyNotification.InboxStyleState inboxStyleState2 = new CrossDeviceSynergyNotification.InboxStyleState(inboxStyleState.getExpandedTitle().getValue(), inboxStyleState.getExpandedSummaryText().getValue(), arrayList3);
        IcdfNotificationManagerOuterClass$MessagingStyleState messagingStyleState = expandedChild.getMessagingStyleState();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        for (int i4 = 0; i4 < messagingStyleState.getMessagesCount(); i4++) {
            arrayList4.add(SynergyNotificationUtils.transfromIcdfMessage(messagingStyleState.getMessages(i4)));
        }
        for (int i5 = 0; i5 < messagingStyleState.getHistoricMessagesCount(); i5++) {
            arrayList5.add(SynergyNotificationUtils.transfromIcdfMessage(messagingStyleState.getHistoricMessages(i5)));
        }
        CrossDeviceSynergyNotification.ExpandedChild expandedChild2 = new CrossDeviceSynergyNotification.ExpandedChild(arrayList, arrayList2, notificationStyle, bigPictureStyleState2, bigTextStyleState2, inboxStyleState2, new CrossDeviceSynergyNotification.MessagingStyleState(messagingStyleState.getConversationTitle().getValue(), arrayList4, arrayList5, new CrossDeviceSynergyNotification.IcdfPerson(messagingStyleState.getPerson().getName().getValue(), "")));
        IcdfNotificationManagerOuterClass$GroupState groupState = icdfNotificationManagerOuterClass$IcdfNotification.getGroupState();
        String value2 = groupState.getGroupName().getValue();
        boolean value3 = groupState.getGroupSummary().getValue();
        boolean value4 = groupState.getChildrenInGroup().getValue();
        IcdfNotificationManagerOuterClass$IcdfHybridNotification groupLine = groupState.getGroupLine();
        CrossDeviceSynergyNotification crossDeviceSynergyNotification = new CrossDeviceSynergyNotification(icdfNotificationManagerOuterClass$IcdfNotification.getPkgName().getValue(), icdfNotificationManagerOuterClass$IcdfNotification.getPinned().getValue(), icdfNotificationManagerOuterClass$IcdfNotification.getOnGoing().getValue(), icdfNotificationManagerOuterClass$IcdfNotification.getKey().getValue(), headerView2, contractedChild2, expandedChild2, new CrossDeviceSynergyNotification.GroupState(value2, value3, value4, new CrossDeviceSynergyNotification.IcdfHybridNotification(groupLine.getTitle().getValue(), groupLine.getText().getValue())), icdfNotificationManagerOuterClass$IcdfNotification.getIsCustomContent().getValue(), icdfNotificationManagerOuterClass$IcdfNotification.getIsVerification().getValue(), icdfNotificationManagerOuterClass$IcdfNotification.getBannerShow().getValue(), icdfNotificationManagerOuterClass$IcdfNotification.getNotificationLevel().getValue(), icdfNotificationManagerOuterClass$IcdfNotification.getUserIdentifier().getValue());
        LogUtil.d(TAG, "onAddNotification synergyNotification key:" + crossDeviceSynergyNotification.getKey());
        DataBusMessage dataBusMessage = new DataBusMessage();
        dataBusMessage.key = Constants.SYNERGY_NOTIFICATION_ADD;
        dataBusMessage.value = new Gson().toJson(crossDeviceSynergyNotification);
        DataBusManager.getInstance().publish(new Gson().toJson(dataBusMessage), str);
    }

    public static final void access$onDeleteNotification(SynergyNotificationManager synergyNotificationManager, String str) {
        LogUtil.d(TAG, "onDeleteNotification key " + str);
        DataBusMessage dataBusMessage = new DataBusMessage();
        dataBusMessage.key = Constants.SYNERGY_NOTIFICATION_DELETE;
        dataBusMessage.value = str;
        DataBusManager.getInstance().publish(new Gson().toJson(dataBusMessage), Constants.TOPIC_Publisher_SYNERGY_PCCONNECT_NOTIFICATION_SYNC);
    }

    public static final void access$onUpdateRankingMap(SynergyNotificationManager synergyNotificationManager, Map map) {
        LogUtil.d(TAG, "onUpdateRankingMap");
        DataBusMessage dataBusMessage = new DataBusMessage();
        dataBusMessage.key = Constants.SYNERGY_NOTIFICATION_UPDATE_RANKING;
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.escapeHtmlChars = false;
        dataBusMessage.value = gsonBuilder.create().toJson(map);
        GsonBuilder gsonBuilder2 = new GsonBuilder();
        gsonBuilder2.escapeHtmlChars = false;
        DataBusManager.getInstance().publish(gsonBuilder2.create().toJson(dataBusMessage), Constants.TOPIC_Publisher_SYNERGY_PCCONNECT_NOTIFICATION_SYNC);
    }

    public static void icdfConsumerDeleteAll() {
        LogUtil.d(TAG, "icdfConsumerDeleteAll");
        IcdfNotificationManagerImpl.CallBack callBack2 = callBack;
        if (callBack2 != null) {
            SynergyCallBackHelper synergyCallBackHelper = ((SynergyCallBackHelper$implCallBack$1) callBack2).this$0;
            Handler mainHandler = synergyCallBackHelper.getMainHandler();
            SynergyCallBackHelper$updateRanking$1 synergyCallBackHelper$updateRanking$1 = new SynergyCallBackHelper$updateRanking$1(2);
            synergyCallBackHelper$updateRanking$1.this$0 = synergyCallBackHelper;
            VarHandle.storeStoreFence();
            mainHandler.post(synergyCallBackHelper$updateRanking$1);
        }
    }

    public static void icdfError() {
        LogUtil.d(TAG, "icdfError");
    }

    public static void icdfNotifyAlive() {
        LogUtil.d(TAG, "icdfNotifyAlive");
    }

    public final Context getMAppContext() {
        Context context = this.mAppContext;
        if (context != null) {
            return context;
        }
        return null;
    }

    public final Intent getSynergyNotificationIntent(String str) {
        LogUtil.d(TAG, "getSynergyNotificationIntent " + str);
        INotificationIntentCallback iNotificationIntentCallback = notificationIntentCallback;
        if (iNotificationIntentCallback != null) {
            return ((SynergyCallBackHelper$implCallBack$1) iNotificationIntentCallback).getNotificationIntent(str);
        }
        return null;
    }

    public final void icdfActionClicked(String str, int i) {
        LogUtil.d(TAG, "icdfActionClicked, key " + str + " actionId " + i);
        IcdfNotificationManagerImpl.CallBack callBack2 = callBack;
        if (callBack2 != null) {
            ((SynergyCallBackHelper$implCallBack$1) callBack2).onActionClicked(str, i);
        }
    }

    public final void icdfAddNotification(String str) {
        IcdfNotificationManagerImpl.CallBack callBack2;
        String str2 = TAG;
        LogUtil.d(str2, "icdfAddNotification, topicName " + str);
        int currentUser = ActivityManager.getCurrentUser();
        LogUtil.d(str2, "sendCurrentUserId, userId " + currentUser);
        DataBusMessage dataBusMessage = new DataBusMessage();
        dataBusMessage.key = Constants.SYNERGY_NOTIFICATION_CURRENT_USER_ID;
        dataBusMessage.value = new Gson().toJson(Integer.valueOf(currentUser));
        DataBusManager.getInstance().publish(new Gson().toJson(dataBusMessage), Constants.TOPIC_Publisher_SYNERGY_PCCONNECT_NOTIFICATION_SYNC);
        if (Intrinsics.areEqual(str, Constants.TOPIC_Subscriber_SYNERGY_PCCONNECT_NOTIFICATION_SYNC)) {
            IcdfNotificationManagerImpl.CallBack callBack3 = callBack;
            if (callBack3 != null) {
                ((SynergyCallBackHelper$implCallBack$1) callBack3).onAddNotification(this.mPcAddNotificationInvoker);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, Constants.TOPIC_Subscriber_SYNERGY_PADCONNECT_NOTIFICATION_SYNC) || (callBack2 = callBack) == null) {
            return;
        }
        ((SynergyCallBackHelper$implCallBack$1) callBack2).onAddNotification(this.mPadAddNotificationInvoker);
    }

    public final void icdfConsumerDelete(String str) {
        LogUtil.d(TAG, "icdfConsumerDelete, key " + str);
        IcdfNotificationManagerImpl.CallBack callBack2 = callBack;
        if (callBack2 != null) {
            ((SynergyCallBackHelper$implCallBack$1) callBack2).onConsumerDelete(str);
        }
    }

    public final void icdfDeleteNotification() {
        LogUtil.d(TAG, "icdfDeleteNotification");
        IcdfNotificationManagerImpl.CallBack callBack2 = callBack;
        if (callBack2 != null) {
            ((SynergyCallBackHelper$implCallBack$1) callBack2).onDeleteNotification(this.deleteNotificationInvoker);
        }
    }

    public final void icdfHeadsUpUnpinned(String str) {
        LogUtil.d(TAG, "icdfHeadsUpUnpinned, key " + str);
        IcdfNotificationManagerImpl.CallBack callBack2 = callBack;
        if (callBack2 != null) {
            ((SynergyCallBackHelper$implCallBack$1) callBack2).onHeadsUpUnpinned(str);
        }
    }

    public final void icdfNotificationClicked(String str) {
        LogUtil.d(TAG, "icdfNotificationClicked, key " + str);
        IcdfNotificationManagerImpl.CallBack callBack2 = callBack;
        if (callBack2 != null) {
            ((SynergyCallBackHelper$implCallBack$1) callBack2).onNotificationClicked(str);
        }
    }

    public final void icdfReplyMessage(String str, String str2, int i) {
        String str3 = TAG;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("icdfReplyMessage, key ", str, ", replyMsg ", str2, ", actionId ");
        sbM.append(i);
        LogUtil.d(str3, sbM.toString());
        IcdfNotificationManagerImpl.CallBack callBack2 = callBack;
        if (callBack2 != null) {
            ((SynergyCallBackHelper$implCallBack$1) callBack2).onReplyMessage(str, str2, i);
        }
    }

    public final void icdfUpdateRankingMap() {
        LogUtil.d(TAG, "icdfUpdateRankingMap");
        IcdfNotificationManagerImpl.CallBack callBack2 = callBack;
        if (callBack2 != null) {
            ((SynergyCallBackHelper$implCallBack$1) callBack2).onUpdateRanking(this.updateRankingInvoker);
        }
    }

    public final void init(Context context) {
        setMAppContext(context.getApplicationContext());
        LogUtil.registerLogSwitchChange(getMAppContext());
        LogUtil.d(TAG, "init");
        DataBusManager dataBusManager = DataBusManager.getInstance();
        dataBusManager.getClass();
        LogUtil.d("DataBusManager", "init");
        PTCConnection pTCConnection = PTCConnection.INSTANCE;
        DataBusManager$$ExternalSyntheticLambda4 dataBusManager$$ExternalSyntheticLambda4 = new DataBusManager$$ExternalSyntheticLambda4();
        dataBusManager$$ExternalSyntheticLambda4.f$0 = dataBusManager;
        VarHandle.storeStoreFence();
        pTCConnection.registerErrorListener(dataBusManager$$ExternalSyntheticLambda4);
    }

    @Override // com.oplus.synergynotificationsdk.callback.UserTracker
    public void onUserChanged(int i, Context context) {
        LogUtil.d(TAG, "onUserChanged, newUser:" + i);
        DataBusMessage dataBusMessage = new DataBusMessage();
        dataBusMessage.key = Constants.SYNERGY_NOTIFICATION_USER_CHANGED;
        dataBusMessage.value = new Gson().toJson(Integer.valueOf(i));
        DataBusManager.getInstance().publish(new Gson().toJson(dataBusMessage), Constants.TOPIC_Publisher_SYNERGY_PCCONNECT_NOTIFICATION_SYNC);
    }

    public final void removeNotificationInvokers(String str) {
        IcdfNotificationManagerImpl.CallBack callBack2;
        LogUtil.d(TAG, "removeNotificationInvokers " + str);
        if (!Intrinsics.areEqual(str, Constants.TOPIC_Publisher_SYNERGY_PCCONNECT_NOTIFICATION_SYNC)) {
            if (!Intrinsics.areEqual(str, Constants.TOPIC_Publisher_SYNERGY_PADCONNECT_NOTIFICATION_SYNC) || (callBack2 = callBack) == null) {
                return;
            }
            ((SynergyCallBackHelper$implCallBack$1) callBack2).onConnectCanceled(0, this.mPadAddNotificationInvoker);
            return;
        }
        IcdfNotificationManagerImpl.CallBack callBack3 = callBack;
        if (callBack3 != null) {
            ((SynergyCallBackHelper$implCallBack$1) callBack3).onConnectCanceled(0, this.mPcAddNotificationInvoker);
        }
        IcdfNotificationManagerImpl.CallBack callBack4 = callBack;
        if (callBack4 != null) {
            ((SynergyCallBackHelper$implCallBack$1) callBack4).onConnectCanceled(1, this.deleteNotificationInvoker);
        }
        IcdfNotificationManagerImpl.CallBack callBack5 = callBack;
        if (callBack5 != null) {
            ((SynergyCallBackHelper$implCallBack$1) callBack5).onConnectCanceled(2, this.updateRankingInvoker);
        }
    }

    public final void setMAppContext(Context context) {
        this.mAppContext = context;
    }
}
