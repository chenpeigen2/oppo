package com.android.systemui.statusbar.notification.collection.inflation;

import android.app.Notification;
import android.app.RemoteInput;
import android.graphics.drawable.Icon;
import android.text.TextUtils;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotifUiAdjustment {
    public static final Companion Companion = new Companion();
    public final boolean isBundled;
    public final boolean isChildInGroup;
    public final boolean isConversation;
    public final boolean isGroupSummary;
    public final boolean isMinimized;
    public final boolean isSnoozeEnabled;
    private final String key;
    private final NotifUiAdjustmentEx notifUiAdjustmentEx;
    public final int redactionType;
    private final List<Notification.Action> smartActions;
    private final List<CharSequence> smartReplies;
    private final String summarization;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final boolean needReinflate(NotifUiAdjustment notifUiAdjustment, NotifUiAdjustment notifUiAdjustment2) {
            if (notifUiAdjustment == notifUiAdjustment2) {
                return false;
            }
            if (notifUiAdjustment.isConversation != notifUiAdjustment2.isConversation || notifUiAdjustment.isSnoozeEnabled != notifUiAdjustment2.isSnoozeEnabled || notifUiAdjustment.isMinimized != notifUiAdjustment2.isMinimized || notifUiAdjustment.getRedactionType() != notifUiAdjustment2.getRedactionType()) {
                return true;
            }
            List<Notification.Action> smartActions = notifUiAdjustment.getSmartActions();
            List<Notification.Action> smartActions2 = notifUiAdjustment2.getSmartActions();
            if (smartActions != smartActions2) {
                if (smartActions.size() != smartActions2.size()) {
                    return true;
                }
                for (Pair pair : SequencesKt___SequencesKt.zip(CollectionsKt___CollectionsKt.asSequence(smartActions), CollectionsKt___CollectionsKt.asSequence(smartActions2))) {
                    if (!TextUtils.equals(((Notification.Action) pair.getFirst()).title, ((Notification.Action) pair.getSecond()).title)) {
                        return true;
                    }
                    Companion companion = NotifUiAdjustment.Companion;
                    Icon icon = ((Notification.Action) pair.getFirst()).getIcon();
                    Icon icon2 = ((Notification.Action) pair.getSecond()).getIcon();
                    companion.getClass();
                    if ((icon != icon2 && (icon == null || icon2 == null || !icon.sameAs(icon2))) || !Intrinsics.areEqual(((Notification.Action) pair.getFirst()).actionIntent, ((Notification.Action) pair.getSecond()).actionIntent)) {
                        return true;
                    }
                    RemoteInput[] remoteInputs = ((Notification.Action) pair.getFirst()).getRemoteInputs();
                    RemoteInput[] remoteInputs2 = ((Notification.Action) pair.getSecond()).getRemoteInputs();
                    if (remoteInputs != remoteInputs2) {
                        if (remoteInputs == null || remoteInputs2 == null || remoteInputs.length != remoteInputs2.length) {
                            return true;
                        }
                        for (Pair pair2 : SequencesKt___SequencesKt.zip(ArraysKt___ArraysKt.asSequence(remoteInputs), ArraysKt___ArraysKt.asSequence(remoteInputs2))) {
                            if (!TextUtils.equals(((RemoteInput) pair2.getFirst()).getLabel(), ((RemoteInput) pair2.getSecond()).getLabel())) {
                                return true;
                            }
                            Companion companion2 = NotifUiAdjustment.Companion;
                            CharSequence[] choices = ((RemoteInput) pair2.getFirst()).getChoices();
                            CharSequence[] choices2 = ((RemoteInput) pair2.getSecond()).getChoices();
                            companion2.getClass();
                            if (choices != choices2) {
                                if (choices == null || choices2 == null || choices.length != choices2.length) {
                                    return true;
                                }
                                for (Pair pair3 : SequencesKt___SequencesKt.zip(ArraysKt___ArraysKt.asSequence(choices), ArraysKt___ArraysKt.asSequence(choices2))) {
                                    if (!TextUtils.equals((CharSequence) pair3.getFirst(), (CharSequence) pair3.getSecond())) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (!Intrinsics.areEqual(notifUiAdjustment2.getSmartReplies(), notifUiAdjustment.getSmartReplies())) {
                return true;
            }
            if (notifUiAdjustment.isChildInGroup || !notifUiAdjustment2.isChildInGroup) {
                return (!notifUiAdjustment.isGroupSummary && notifUiAdjustment2.isGroupSummary) || !Intrinsics.areEqual(notifUiAdjustment.getSummarization(), notifUiAdjustment2.getSummarization()) || notifUiAdjustment.notifUiAdjustmentEx.isDiffTo(notifUiAdjustment2.notifUiAdjustmentEx) || notifUiAdjustment.isBundled != notifUiAdjustment2.isBundled;
            }
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NotifUiAdjustment(String str, List<? extends Notification.Action> list, List<? extends CharSequence> list2, boolean z, boolean z2, boolean z3, int i, boolean z4, boolean z5, String str2, NotifUiAdjustmentEx notifUiAdjustmentEx, boolean z6) {
        this.key = str;
        this.smartActions = list;
        this.smartReplies = list2;
        this.isConversation = z;
        this.isSnoozeEnabled = z2;
        this.isMinimized = z3;
        this.redactionType = i;
        this.isChildInGroup = z4;
        this.isGroupSummary = z5;
        this.summarization = str2;
        this.notifUiAdjustmentEx = notifUiAdjustmentEx;
        this.isBundled = z6;
    }

    public static final boolean needReinflate(NotifUiAdjustment notifUiAdjustment, NotifUiAdjustment notifUiAdjustment2) {
        return Companion.needReinflate(notifUiAdjustment, notifUiAdjustment2);
    }

    public final String getKey() {
        return this.key;
    }

    public final int getRedactionType() {
        return this.redactionType;
    }

    public final List<Notification.Action> getSmartActions() {
        return this.smartActions;
    }

    public final List<CharSequence> getSmartReplies() {
        return this.smartReplies;
    }

    public final String getSummarization() {
        return this.summarization;
    }
}
