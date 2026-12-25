package com.oplus.synergynotificationsdk.dbs;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.oplus.synergynotificationsdk.SynergyNotificationManager;
import com.oplus.synergynotificationsdk.contants.Constants;
import com.oplus.synergynotificationsdk.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SynergyNotificationDbsReceiver extends BroadcastReceiver {
    public static final String ACTION_SUBSCRIBER = "com.oplus.onet.DBS_STATIC_SUBSCRIBER";
    public static final Companion Companion = new Companion();
    public static final String KEY_BROADCAST_BUNDLE = "key_broadcast_bundle";
    public static final String KEY_BROADCAST_EVENT = "key_broadcast_event";
    public static final String KEY_FROM_DEVICE = "key_from_device";
    public static final String KEY_MSG_PAYLOAD = "key_msg_payload";
    public static final String KEY_TOPIC_NAME = "key_topic_name";
    public static final String STATE_MSG_RECEIVED = "state_msg_received";
    private static final String TAG = "SynergyNotificationDbsReceiver";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String stringExtra;
        LogUtil.d(TAG, "onReceive:" + intent.getAction());
        if (ACTION_SUBSCRIBER.equals(intent.getAction())) {
            try {
                stringExtra = intent.getStringExtra(KEY_BROADCAST_EVENT);
            } catch (Exception e) {
                LogUtil.e("IntentUtil", e.toString());
                stringExtra = "";
            }
            if (TextUtils.equals(stringExtra, STATE_MSG_RECEIVED)) {
                Bundle bundle = new Bundle();
                try {
                    bundle = intent.getBundleExtra(KEY_BROADCAST_BUNDLE);
                } catch (Exception e2) {
                    LogUtil.e("IntentUtil", e2.toString());
                }
                if (bundle != null) {
                    String string = bundle.getString(KEY_TOPIC_NAME);
                    String string2 = bundle.getString(KEY_MSG_PAYLOAD);
                    StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("payload ", new Gson().toJson(string2), " deviceId = ", bundle.getString(KEY_FROM_DEVICE), "  ");
                    sbM.append(string);
                    LogUtil.d(TAG, sbM.toString());
                    if (Constants.TOPIC_Subscriber_SYNERGY_PCCONNECT_NOTIFICATION_SYNC.equals(string)) {
                        DataBusManager.getInstance().getClass();
                        LogUtil.d("DataBusManager", "handleSubscriberEventMSGReceived,topicName:" + string + " message:" + string2);
                        try {
                            JsonObject jsonObject = (JsonObject) DataBusManager.GSON.fromJson(JsonObject.class, string2);
                            if (jsonObject == null || !jsonObject.members.containsKey(Constants.KEY)) {
                                LogUtil.w("DataBusManager", "handleSubscriberEventMSGReceived: invalid message=" + string2);
                            } else {
                                String asString = jsonObject.get(Constants.KEY).getAsString();
                                if (Constants.SYNERGY_NOTIFICATION_ADD.equals(asString)) {
                                    SynergyNotificationManager.Companion.getInstance().icdfAddNotification(string);
                                } else if (Constants.SYNERGY_NOTIFICATION_CONSUMER_DELETE.equals(asString)) {
                                    SynergyNotificationManager.Companion.getInstance().icdfConsumerDelete(jsonObject.get("value").getAsString());
                                } else if (Constants.SYNERGY_NOTIFICATION_CONSUMER_DELETE_ALL.equals(asString)) {
                                    SynergyNotificationManager.Companion.getInstance().getClass();
                                    SynergyNotificationManager.icdfConsumerDeleteAll();
                                } else if (Constants.SYNERGY_NOTIFICATION_CLICKED.equals(asString)) {
                                    SynergyNotificationManager.Companion.getInstance().icdfNotificationClicked(jsonObject.get("value").getAsString());
                                } else if (Constants.SYNERGY_NOTIFICATION_ACTION_CLICKED.equals(asString)) {
                                    JsonObject jsonObject2 = (JsonObject) jsonObject.members.get("value");
                                    SynergyNotificationManager.Companion.getInstance().icdfActionClicked(jsonObject2.get(Constants.NOTIFICATION_ENTRY_KEY).getAsString(), jsonObject2.get(Constants.ACTION_ID).getAsInt());
                                } else if (Constants.SYNERGY_NOTIFICATION_REPLAY_MESSAGE.equals(asString)) {
                                    JsonObject jsonObject3 = (JsonObject) jsonObject.members.get("value");
                                    SynergyNotificationManager.Companion.getInstance().icdfReplyMessage(jsonObject3.get(Constants.NOTIFICATION_ENTRY_KEY).getAsString(), jsonObject3.get(Constants.REPLY_MSG).getAsString(), jsonObject3.get(Constants.ACTION_ID).getAsInt());
                                } else if (Constants.SYNERGY_NOTIFICATION_HEADS_UP_UNPINNED.equals(asString)) {
                                    SynergyNotificationManager.Companion.getInstance().icdfHeadsUpUnpinned(jsonObject.get("value").getAsString());
                                } else if (Constants.SYNERGY_NOTIFICATION_NOTIFY_ALIVE.equals(asString)) {
                                    SynergyNotificationManager.Companion.getInstance().getClass();
                                    SynergyNotificationManager.icdfNotifyAlive();
                                } else if (Constants.SYNERGY_NOTIFICATION_UPDATE_RANKING.equals(asString)) {
                                    SynergyNotificationManager.Companion.getInstance().icdfUpdateRankingMap();
                                } else if (Constants.SYNERGY_NOTIFICATION_DELETE.equals(asString)) {
                                    SynergyNotificationManager.Companion.getInstance().icdfDeleteNotification();
                                } else if (Constants.SYNERGY_NOTIFICATION_ERROR.equals(asString)) {
                                    SynergyNotificationManager.Companion.getInstance().getClass();
                                    SynergyNotificationManager.icdfError();
                                } else {
                                    LogUtil.e("DataBusManager", "UnKnow topic received");
                                }
                            }
                        } catch (Exception e3) {
                            LogUtil.e("DataBusManager", "exception " + e3);
                        }
                    }
                }
            }
        }
    }
}
