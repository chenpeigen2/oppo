package com.android.systemui.statusbar.notification.row.ui.viewmodel;

import com.android.systemui.statusbar.notification.shared.Metric;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SingleLineViewPayload {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ConversationData implements SingleLineViewPayload {
        private final ConversationAvatar avatar;
        private final CharSequence conversationSenderName;
        private final CharSequence summarization;

        public ConversationData(CharSequence charSequence, ConversationAvatar conversationAvatar, CharSequence charSequence2) {
            this.conversationSenderName = charSequence;
            this.avatar = conversationAvatar;
            this.summarization = charSequence2;
        }

        public final CharSequence component1() {
            return this.conversationSenderName;
        }

        public final ConversationAvatar component2() {
            return this.avatar;
        }

        public final CharSequence component3() {
            return this.summarization;
        }

        public final ConversationData copy(CharSequence charSequence, ConversationAvatar conversationAvatar, CharSequence charSequence2) {
            return new ConversationData(charSequence, conversationAvatar, charSequence2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConversationData)) {
                return false;
            }
            ConversationData conversationData = (ConversationData) obj;
            return Intrinsics.areEqual(this.conversationSenderName, conversationData.conversationSenderName) && Intrinsics.areEqual(this.avatar, conversationData.avatar) && Intrinsics.areEqual(this.summarization, conversationData.summarization);
        }

        public final ConversationAvatar getAvatar() {
            return this.avatar;
        }

        public final CharSequence getConversationSenderName() {
            return this.conversationSenderName;
        }

        public final CharSequence getSummarization() {
            return this.summarization;
        }

        public final int hashCode() {
            CharSequence charSequence = this.conversationSenderName;
            int iHashCode = (this.avatar.hashCode() + ((charSequence == null ? 0 : charSequence.hashCode()) * 31)) * 31;
            CharSequence charSequence2 = this.summarization;
            return iHashCode + (charSequence2 != null ? charSequence2.hashCode() : 0);
        }

        public String toString() {
            CharSequence charSequence = this.conversationSenderName;
            return "ConversationData(conversationSenderName=" + ((Object) charSequence) + ", avatar=" + this.avatar + ", summarization=" + ((Object) this.summarization) + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class MetricPayload implements SingleLineViewPayload {
        private final Metric data;

        public MetricPayload(Metric metric) {
            this.data = metric;
        }

        public final Metric component1() {
            return this.data;
        }

        public final MetricPayload copy(Metric metric) {
            return new MetricPayload(metric);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MetricPayload) && Intrinsics.areEqual(this.data, ((MetricPayload) obj).data);
        }

        public final Metric getData() {
            return this.data;
        }

        public final int hashCode() {
            return this.data.hashCode();
        }

        public String toString() {
            return "MetricPayload(data=" + this.data + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class StandardPayload implements SingleLineViewPayload {
        public static final StandardPayload INSTANCE = new StandardPayload();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof StandardPayload);
        }

        public final int hashCode() {
            return -1056225769;
        }

        public String toString() {
            return "StandardPayload";
        }
    }
}
