package com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.SeenNotificationsInteractor;
import com.android.systemui.statusbar.notification.footer.ui.viewmodel.FooterMessageViewModel;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class EmptyShadeViewModel extends FlowDumperImpl {
    private final Lazy areNotificationsHiddenInShade$delegate;
    private final Context context;
    private final Lazy footer$delegate;
    private final StateFlow hasFilteredOutSeenNotifications;
    private final Lazy message$delegate;
    private final Lazy onClick$delegate;
    private final Context oplusContext;
    private final Lazy primaryLocale$delegate;
    private final Lazy text$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        EmptyShadeViewModel create();
    }

    public static FooterMessageViewModel $r8$lambda$x9KX3i6bNohKQ1x3wfN1K00DvBI(EmptyShadeViewModel emptyShadeViewModel) {
        return new FooterMessageViewModel(R.string.unlock_to_see_notif_text, R.drawable.ic_friction_lock_closed, emptyShadeViewModel.hasFilteredOutSeenNotifications);
    }

    public EmptyShadeViewModel(Context context, ZenModeInteractor zenModeInteractor, SeenNotificationsInteractor seenNotificationsInteractor, NotificationSettingsInteractor notificationSettingsInteractor, ConfigurationInteractor configurationInteractor, CoroutineDispatcher coroutineDispatcher, DumpManager dumpManager, Context context2) {
        super(dumpManager, null);
        this.context = context;
        this.oplusContext = context2;
        int i = 0;
        EmptyShadeViewModel$$ExternalSyntheticLambda0 emptyShadeViewModel$$ExternalSyntheticLambda0 = new EmptyShadeViewModel$$ExternalSyntheticLambda0(i);
        emptyShadeViewModel$$ExternalSyntheticLambda0.f$0 = this;
        emptyShadeViewModel$$ExternalSyntheticLambda0.f$1 = zenModeInteractor;
        emptyShadeViewModel$$ExternalSyntheticLambda0.f$2 = coroutineDispatcher;
        VarHandle.storeStoreFence();
        this.areNotificationsHiddenInShade$delegate = LazyKt__LazyJVMKt.lazy(emptyShadeViewModel$$ExternalSyntheticLambda0);
        this.hasFilteredOutSeenNotifications = dumpValue(seenNotificationsInteractor.getHasFilteredOutSeenNotifications(), "hasFilteredOutSeenNotifications");
        EmptyShadeViewModel$$ExternalSyntheticLambda1 emptyShadeViewModel$$ExternalSyntheticLambda1 = new EmptyShadeViewModel$$ExternalSyntheticLambda1(i);
        emptyShadeViewModel$$ExternalSyntheticLambda1.f$0 = configurationInteractor;
        VarHandle.storeStoreFence();
        this.primaryLocale$delegate = LazyKt__LazyJVMKt.lazy(emptyShadeViewModel$$ExternalSyntheticLambda1);
        EmptyShadeViewModel$$ExternalSyntheticLambda2 emptyShadeViewModel$$ExternalSyntheticLambda2 = new EmptyShadeViewModel$$ExternalSyntheticLambda2();
        VarHandle.storeStoreFence();
        this.message$delegate = LazyKt__LazyJVMKt.lazy(emptyShadeViewModel$$ExternalSyntheticLambda2);
        int i2 = 1;
        EmptyShadeViewModel$$ExternalSyntheticLambda0 emptyShadeViewModel$$ExternalSyntheticLambda02 = new EmptyShadeViewModel$$ExternalSyntheticLambda0(i2);
        emptyShadeViewModel$$ExternalSyntheticLambda02.f$1 = zenModeInteractor;
        emptyShadeViewModel$$ExternalSyntheticLambda02.f$0 = this;
        emptyShadeViewModel$$ExternalSyntheticLambda02.f$2 = coroutineDispatcher;
        VarHandle.storeStoreFence();
        this.text$delegate = LazyKt__LazyJVMKt.lazy(emptyShadeViewModel$$ExternalSyntheticLambda02);
        EmptyShadeViewModel$$ExternalSyntheticLambda1 emptyShadeViewModel$$ExternalSyntheticLambda12 = new EmptyShadeViewModel$$ExternalSyntheticLambda1(i2);
        emptyShadeViewModel$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.footer$delegate = LazyKt__LazyJVMKt.lazy(emptyShadeViewModel$$ExternalSyntheticLambda12);
        EmptyShadeViewModel$$ExternalSyntheticLambda0 emptyShadeViewModel$$ExternalSyntheticLambda03 = new EmptyShadeViewModel$$ExternalSyntheticLambda0(2);
        emptyShadeViewModel$$ExternalSyntheticLambda03.f$1 = zenModeInteractor;
        emptyShadeViewModel$$ExternalSyntheticLambda03.f$0 = notificationSettingsInteractor;
        emptyShadeViewModel$$ExternalSyntheticLambda03.f$2 = coroutineDispatcher;
        VarHandle.storeStoreFence();
        this.onClick$delegate = LazyKt__LazyJVMKt.lazy(emptyShadeViewModel$$ExternalSyntheticLambda03);
    }

    private final Flow getPrimaryLocale() {
        return (Flow) this.primaryLocale$delegate.getValue();
    }

    public final Flow getAreNotificationsHiddenInShade() {
        return (Flow) this.areNotificationsHiddenInShade$delegate.getValue();
    }

    public final FooterMessageViewModel getFooter() {
        return (FooterMessageViewModel) this.footer$delegate.getValue();
    }

    public final StateFlow getHasFilteredOutSeenNotifications() {
        return this.hasFilteredOutSeenNotifications;
    }

    public final Flow getMessage() {
        return (Flow) this.message$delegate.getValue();
    }

    public final Flow getOnClick() {
        return (Flow) this.onClick$delegate.getValue();
    }

    public final Flow getText() {
        return (Flow) this.text$delegate.getValue();
    }
}
