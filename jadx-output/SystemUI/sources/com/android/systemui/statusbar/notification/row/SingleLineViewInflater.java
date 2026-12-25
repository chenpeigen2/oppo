package com.android.systemui.statusbar.notification.row;

import android.app.Notification;
import android.app.Person;
import android.app.RemoteInputHistoryItem;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Trace;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.android.app.tracing.TraceUtilsKt;
import com.android.internal.widget.MessagingMessage;
import com.android.internal.widget.PeopleHelper;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.ConversationAvatar;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.FacePile;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.SingleIcon;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.SingleLineViewModel;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.SingleLineViewPayload;
import com.android.systemui.statusbar.notification.shared.Metric;
import com.android.systemui.statusbar.notification.shared.MetricKt;
import com.oplus.systemui.notification.row.OplusSingletonContentViewExt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SingleLineViewInflater {
    public static final String TAG = "SingleLineViewInflater";
    public static final SingleLineViewInflater INSTANCE = new SingleLineViewInflater();
    private static final PeopleHelper peopleHelper = new PeopleHelper();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class ConversationTextData {
        private final CharSequence conversationText;
        private final CharSequence conversationTitle;
        public final boolean isRemoteInputHistory;
        private final CharSequence senderName;

        public ConversationTextData(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, boolean z) {
            this.conversationTitle = charSequence;
            this.conversationText = charSequence2;
            this.senderName = charSequence3;
            this.isRemoteInputHistory = z;
        }

        public final CharSequence component1() {
            return this.conversationTitle;
        }

        public final CharSequence component2() {
            return this.conversationText;
        }

        public final CharSequence component3() {
            return this.senderName;
        }

        public final ConversationTextData copy(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, boolean z) {
            return new ConversationTextData(charSequence, charSequence2, charSequence3, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConversationTextData)) {
                return false;
            }
            ConversationTextData conversationTextData = (ConversationTextData) obj;
            return Intrinsics.areEqual(this.conversationTitle, conversationTextData.conversationTitle) && Intrinsics.areEqual(this.conversationText, conversationTextData.conversationText) && Intrinsics.areEqual(this.senderName, conversationTextData.senderName) && this.isRemoteInputHistory == conversationTextData.isRemoteInputHistory;
        }

        public final CharSequence getConversationText() {
            return this.conversationText;
        }

        public final CharSequence getConversationTitle() {
            return this.conversationTitle;
        }

        public final CharSequence getSenderName() {
            return this.senderName;
        }

        public final int hashCode() {
            int iHashCode = this.conversationTitle.hashCode() * 31;
            CharSequence charSequence = this.conversationText;
            int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            CharSequence charSequence2 = this.senderName;
            return Boolean.hashCode(this.isRemoteInputHistory) + ((iHashCode2 + (charSequence2 != null ? charSequence2.hashCode() : 0)) * 31);
        }

        public String toString() {
            return "ConversationTextData(conversationTitle=" + ((Object) this.conversationTitle) + ", conversationText=" + ((Object) this.conversationText) + ", senderName=" + ((Object) this.senderName) + ", isRemoteInputHistory=" + this.isRemoteInputHistory + ")";
        }
    }

    private SingleLineViewInflater() {
    }

    public static Icon getDefaultAvatar(Notification.Builder builder, CharSequence charSequence, PeopleHelper.NameToPrefixMap nameToPrefixMap) {
        String prefix;
        int smallIconColor = builder.getSmallIconColor(false);
        String str = "";
        if (charSequence == null || charSequence.length() == 0) {
            return peopleHelper.createAvatarSymbol("", "", smallIconColor);
        }
        if (nameToPrefixMap != null && (prefix = nameToPrefixMap.getPrefix(charSequence)) != null) {
            str = prefix;
        }
        return peopleHelper.createAvatarSymbol(charSequence, str, smallIconColor);
    }

    public static final HybridNotificationView inflatePrivateSingleLineView(SingleLineViewPayload singleLineViewPayload, int i, NotificationEntry notificationEntry, Context context, NotificationRowContentBinderLogger notificationRowContentBinderLogger) {
        if ((i & 16) == 0) {
            return null;
        }
        INSTANCE.getClass();
        return inflateSingleLineView(singleLineViewPayload, i, notificationEntry, context, notificationRowContentBinderLogger);
    }

    public static final HybridNotificationView inflatePublicSingleLineView(SingleLineViewPayload singleLineViewPayload, int i, NotificationEntry notificationEntry, Context context, NotificationRowContentBinderLogger notificationRowContentBinderLogger) {
        if ((i & 128) == 0) {
            return null;
        }
        INSTANCE.getClass();
        return inflateSingleLineView(singleLineViewPayload, i, notificationEntry, context, notificationRowContentBinderLogger);
    }

    public static final SingleLineViewModel inflatePublicSingleLineViewModel(Context context, boolean z) {
        return new SingleLineViewModel(context.getString(R.string.public_notification_single_line_title), null, null, z ? new SingleLineViewPayload.ConversationData(null, new SingleIcon(context.getDrawable(R.drawable.ic_public_notification_single_line_icon)), null) : SingleLineViewPayload.StandardPayload.INSTANCE);
    }

    public static HybridNotificationView inflateSingleLineView(SingleLineViewPayload singleLineViewPayload, int i, NotificationEntry notificationEntry, Context context, NotificationRowContentBinderLogger notificationRowContentBinderLogger) {
        notificationRowContentBinderLogger.logInflateSingleLine(NotificationUtilsKt.getLogKeyNonNull(notificationEntry), i, singleLineViewPayload.getClass().getSimpleName());
        notificationRowContentBinderLogger.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(notificationEntry), "inflating single-line content view");
        String str = Trace.isTagEnabled(4096L) ? "SingleLineViewInflater#inflateSingleLineView" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            HybridNotificationView hybridNotificationView = (HybridNotificationView) LayoutInflater.from(context).inflate(HybridNotificationView.getLayoutResource(singleLineViewPayload), (ViewGroup) null);
            if (hybridNotificationView == null) {
                Log.wtf(TAG, "Single-line view inflation result is null for entry: " + NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
            }
            return hybridNotificationView;
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public static final SingleLineViewModel inflateSingleLineViewModel(Notification notification, Notification.MessagingStyle messagingStyle, Notification.MetricStyle metricStyle, Notification.Builder builder, Context context, boolean z, CharSequence charSequence) {
        CharSequence charSequence2;
        CharSequence name;
        ConversationTextData conversationTextData;
        List listEmptyList;
        boolean z2;
        Notification.MessagingStyle.Message message;
        CharSequence charSequence3;
        CharSequence charSequence4;
        ArrayList arrayList;
        ConversationAvatar singleIcon;
        CharSequence senderName;
        Icon defaultAvatar;
        CharSequence name2;
        CharSequence conversationText;
        CharSequence conversationTitle;
        RemoteInputHistoryItem remoteInputHistoryItem;
        CharSequence text;
        peopleHelper.init(context);
        CharSequence charSequence5 = notification.extras.getCharSequence("android.title");
        if (charSequence5 == null) {
            charSequence5 = notification.extras.getCharSequence("android.title.big");
        }
        if (z) {
            charSequence2 = context.getString(R.string.redacted_otp_notification_single_line_text);
        } else {
            charSequence2 = notification.extras.getCharSequence("android.text");
            if (charSequence2 == null) {
                charSequence2 = notification.extras.getCharSequence("android.bigText");
            }
        }
        if (metricStyle != null) {
            return new SingleLineViewModel(charSequence5, null, z ? null : charSequence, new SingleLineViewPayload.MetricPayload((Metric) SequencesKt___SequencesKt.first(MetricKt.extractMetrics(metricStyle, context))));
        }
        if (messagingStyle == null) {
            CharSequence charSequence6 = charSequence;
            if (!TextUtils.isEmpty(charSequence5) || !TextUtils.isEmpty(charSequence2)) {
                if (z) {
                    charSequence6 = null;
                }
                return new SingleLineViewModel(charSequence5, charSequence2, charSequence6, SingleLineViewPayload.StandardPayload.INSTANCE);
            }
            String string = context.getString(R.string.empty_notification_single_line_title);
            if (z) {
                charSequence6 = null;
            }
            return new SingleLineViewModel(string, null, charSequence6, SingleLineViewPayload.StandardPayload.INSTANCE);
        }
        boolean zIsGroupConversation = messagingStyle.isGroupConversation();
        INSTANCE.getClass();
        RemoteInputHistoryItem[] remoteInputHistoryItems = notification.getRemoteInputHistoryItems();
        Notification.MessagingStyle.Message message2 = (remoteInputHistoryItems == null || (remoteInputHistoryItem = (RemoteInputHistoryItem) ArraysKt___ArraysKt.lastOrNull(remoteInputHistoryItems)) == null || (text = remoteInputHistoryItem.getText()) == null) ? null : new Notification.MessagingStyle.Message(text, 0L, null, true);
        if (message2 == null) {
            message2 = (Notification.MessagingStyle.Message) CollectionsKt___CollectionsKt.lastOrNull((List) messagingStyle.getMessages());
        }
        if (message2 == null) {
            conversationTextData = null;
        } else {
            CharSequence text2 = message2.getText();
            if (text2 == null && MessagingMessage.hasImage(message2)) {
                if (MessagingMessage.hasImage(message2)) {
                    SpannableString spannableString = new SpannableString(context.getResources().getString(android.R.string.expand_button_content_description_collapsed));
                    spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 17);
                    text2 = spannableString;
                } else {
                    text2 = null;
                }
            }
            Person senderPerson = message2.getSenderPerson();
            if (senderPerson == null || (name = senderPerson.getName()) == null) {
                name = messagingStyle.getUser().getName();
            }
            String string2 = context.getResources().getString(android.R.string.expand_button_content_description_expanded, name != null ? name.toString() : null);
            CharSequence conversationTitle2 = messagingStyle.getConversationTitle();
            if (conversationTitle2 == null) {
                if (messagingStyle.isGroupConversation()) {
                    conversationTitle2 = context.getResources().getString(android.R.string.expires_on);
                    conversationTitle2.getClass();
                } else {
                    conversationTitle2 = string2 == null ? context.getResources().getString(android.R.string.ext_media_badremoval_notification_message) : string2;
                }
            }
            conversationTextData = new ConversationTextData(conversationTitle2, text2, string2, message2.isRemoteInputHistory());
        }
        if (conversationTextData != null && (conversationTitle = conversationTextData.getConversationTitle()) != null && conversationTitle.length() > 0) {
            charSequence5 = conversationTextData.getConversationTitle();
        }
        if (!z && conversationTextData != null && (conversationText = conversationTextData.getConversationText()) != null && conversationText.length() > 0) {
            charSequence2 = conversationTextData.getConversationText();
        }
        if ((charSequence5 == null || charSequence5.length() == 0) && (charSequence2 == null || charSequence2.length() == 0)) {
            Pair<String, String> emptySingleLineViewTitleAndContent = ((OplusSingletonContentViewExt) DependencyEx.sDependency.getDependency(OplusSingletonContentViewExt.class)).getEmptySingleLineViewTitleAndContent(context, notification);
            String first = emptySingleLineViewTitleAndContent.getFirst();
            charSequence2 = emptySingleLineViewTitleAndContent.getSecond();
            charSequence5 = first;
        }
        Person user = messagingStyle.getUser();
        CharSequence name3 = user.getKey() == null ? user.getName() : user.getKey();
        Icon shortcutIcon = messagingStyle.getShortcutIcon();
        String conversationTitle3 = messagingStyle.getConversationTitle();
        List<Notification.MessagingStyle.Message> messages = messagingStyle.getMessages();
        List<Notification.MessagingStyle.Message> historicMessages = messagingStyle.getHistoricMessages();
        if (messages.isEmpty() && historicMessages.isEmpty()) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            ArrayList arrayList2 = new ArrayList();
            int size = historicMessages.size();
            int size2 = messages.size() + size;
            CharSequence charSequence7 = null;
            ArrayList arrayList3 = null;
            int i = 0;
            while (i < size2) {
                if (i < size) {
                    z2 = zIsGroupConversation;
                    message = historicMessages.get(i);
                } else {
                    z2 = zIsGroupConversation;
                    message = messages.get(i - size);
                }
                Person senderPerson2 = message.getSenderPerson();
                if (senderPerson2 != null) {
                    CharSequence name4 = senderPerson2.getKey() == null ? senderPerson2.getName() : senderPerson2.getKey();
                    charSequence3 = charSequence5;
                    charSequence4 = name4;
                } else {
                    charSequence3 = charSequence5;
                    charSequence4 = null;
                }
                if (arrayList3 == null || !Intrinsics.areEqual(charSequence4, charSequence7)) {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList2.add(arrayList4);
                    CharSequence charSequence8 = charSequence4;
                    arrayList = arrayList4;
                    charSequence7 = charSequence8;
                } else {
                    arrayList = arrayList3;
                }
                arrayList.add(message);
                i++;
                arrayList3 = arrayList;
                zIsGroupConversation = z2;
                charSequence5 = charSequence3;
            }
            listEmptyList = arrayList2;
        }
        boolean z3 = zIsGroupConversation;
        CharSequence charSequence9 = charSequence5;
        PeopleHelper.NameToPrefixMap nameToPrefixMapMapUniqueNamesToPrefixWithGroupList = peopleHelper.mapUniqueNamesToPrefixWithGroupList(listEmptyList);
        if (!z3) {
            for (int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(messagingStyle.getMessages()); -1 < lastIndex; lastIndex--) {
                Person senderPerson3 = messagingStyle.getMessages().get(lastIndex).getSenderPerson();
                CharSequence name5 = senderPerson3 != null ? senderPerson3.getKey() == null ? senderPerson3.getName() : senderPerson3.getKey() : null;
                if ((senderPerson3 != null && !Intrinsics.areEqual(name5, name3)) || lastIndex == 0) {
                    if (conversationTitle3 == null || conversationTitle3.length() == 0) {
                        conversationTitle3 = (senderPerson3 == null || (name2 = senderPerson3.getName()) == null) ? "" : name2;
                    }
                    if (shortcutIcon == null) {
                        Icon icon = senderPerson3 != null ? senderPerson3.getIcon() : null;
                        if (icon == null) {
                            icon = getDefaultAvatar(builder, conversationTitle3, null);
                        }
                        shortcutIcon = icon;
                    }
                }
            }
        }
        if (shortcutIcon == null) {
            shortcutIcon = notification.getLargeIcon();
        }
        if (z3 && shortcutIcon == null) {
            int lastIndex2 = CollectionsKt__CollectionsKt.getLastIndex(listEmptyList);
            CharSequence charSequence10 = null;
            Icon defaultAvatar2 = null;
            while (true) {
                if (-1 >= lastIndex2) {
                    defaultAvatar = null;
                    break;
                }
                Person senderPerson4 = ((Notification.MessagingStyle.Message) ((List) listEmptyList.get(lastIndex2)).get(0)).getSenderPerson();
                if (senderPerson4 == null) {
                    senderPerson4 = messagingStyle.getUser();
                }
                CharSequence name6 = senderPerson4.getKey() == null ? senderPerson4.getName() : senderPerson4.getKey();
                boolean zAreEqual = Intrinsics.areEqual(name6, name3);
                boolean zAreEqual2 = Intrinsics.areEqual(name6, charSequence10);
                if ((!zAreEqual && !zAreEqual2) || (lastIndex2 == 0 && charSequence10 == null)) {
                    if (defaultAvatar2 == null) {
                        Icon icon2 = senderPerson4.getIcon();
                        if (icon2 == null) {
                            icon2 = getDefaultAvatar(builder, senderPerson4.getName(), nameToPrefixMapMapUniqueNamesToPrefixWithGroupList);
                        }
                        defaultAvatar2 = icon2;
                        charSequence10 = name6;
                    } else {
                        Icon icon3 = senderPerson4.getIcon();
                        defaultAvatar = icon3 == null ? getDefaultAvatar(builder, senderPerson4.getName(), nameToPrefixMapMapUniqueNamesToPrefixWithGroupList) : icon3;
                    }
                }
                lastIndex2--;
            }
            if (defaultAvatar2 == null) {
                defaultAvatar2 = getDefaultAvatar(builder, "", null);
            }
            if (defaultAvatar == null) {
                defaultAvatar = getDefaultAvatar(builder, "", null);
            }
            singleIcon = new FacePile(defaultAvatar.loadDrawable(context), defaultAvatar2.loadDrawable(context), builder.getBackgroundColor(false));
        } else {
            singleIcon = new SingleIcon(shortcutIcon != null ? shortcutIcon.loadDrawable(context) : null);
        }
        if (conversationTextData == null || (senderName = conversationTextData.getSenderName()) == null || (!z3 && !conversationTextData.isRemoteInputHistory)) {
            senderName = null;
        }
        CharSequence charSequence11 = charSequence;
        SingleLineViewPayload.ConversationData conversationData = new SingleLineViewPayload.ConversationData(senderName, singleIcon, charSequence11);
        CharSequence charSequence12 = charSequence9;
        CharSequence charSequence13 = charSequence2;
        if (z) {
            charSequence11 = null;
        }
        return new SingleLineViewModel(charSequence12, charSequence13, charSequence11, conversationData);
    }
}
