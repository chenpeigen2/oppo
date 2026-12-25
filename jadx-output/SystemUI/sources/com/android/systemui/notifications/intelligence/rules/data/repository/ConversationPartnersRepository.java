package com.android.systemui.notifications.intelligence.rules.data.repository;

import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ConversationPartnersRepository {
    Object fetchRecentConversationPartners(Continuation continuation);

    Object lookupConversationPartner(String str, Continuation continuation);
}
