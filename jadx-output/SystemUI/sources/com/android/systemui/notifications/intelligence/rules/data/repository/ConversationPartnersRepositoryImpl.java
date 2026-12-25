package com.android.systemui.notifications.intelligence.rules.data.repository;

import android.app.people.IPeopleManager;
import android.content.pm.LauncherApps;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.notifications.content.icon.AppIconProvider;
import com.android.systemui.user.data.repository.UserRepository;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ConversationPartnersRepositoryImpl implements ConversationPartnersRepository {
    private final AppIconProvider appIconProvider;
    private final CoroutineDispatcher backgroundDispatcher;
    private final LauncherApps launcherApps;
    private final Logger logger;
    private final IPeopleManager peopleManager;
    private final UserRepository userRepository;

    public ConversationPartnersRepositoryImpl(LauncherApps launcherApps, CoroutineDispatcher coroutineDispatcher, AppIconProvider appIconProvider, UserRepository userRepository, IPeopleManager iPeopleManager, LogBuffer logBuffer) {
        this.launcherApps = launcherApps;
        this.backgroundDispatcher = coroutineDispatcher;
        this.appIconProvider = appIconProvider;
        this.userRepository = userRepository;
        this.peopleManager = iPeopleManager;
        this.logger = new Logger(logBuffer, "ConversationsRepo");
    }

    private static /* synthetic */ void getBackgroundDispatcher$annotations() {
    }

    @Override // com.android.systemui.notifications.intelligence.rules.data.repository.ConversationPartnersRepository
    public Object fetchRecentConversationPartners(Continuation continuation) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.android.systemui.notifications.intelligence.rules.data.repository.ConversationPartnersRepository
    public Object lookupConversationPartner(String str, Continuation continuation) {
        return null;
    }
}
