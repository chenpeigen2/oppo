package com.android.systemui.statusbar.notification.collection.coordinator;

import android.app.INotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemProperties;
import android.service.notification.DynamicBundle;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.notification.OnboardingAffordanceManager;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.BundleSpec;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.BundleCoordinator;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifBundler;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.statusbar.notification.collection.render.BundleBarn;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BundleCoordinator implements Coordinator {
    public static final Companion Companion = new Companion();
    public static final String TAG = "BundleCoordinator";
    private static final String debugBundleAppName;
    private final Executor backgroundExecutor;
    private final BroadcastDispatcher broadcastDispatcher;
    private final OnBeforeRenderListListener bundleAppDataUpdater;
    private final BundleBarn bundleBarn;
    private final OnBeforeFinalizeFilterListener bundleCountUpdater;
    private final NotifFilter bundleFilter;
    private final OnBeforeRenderListListener bundleMembershipUpdater;
    private final NotifBundler bundler;
    private final CoroutineScope coroutineScope;
    private final Executor mainExecutor;
    private final INotificationManager notificationManager;
    private final OnboardingAffordanceManager onboardingAffordanceManager;
    private final SystemClock systemClock;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void debugBundleLog(String str, Function0 function0) {
            Companion companion = BundleCoordinator.Companion;
        }

        public final String getDebugBundleAppName() {
            return BundleCoordinator.debugBundleAppName;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.BundleCoordinator$attach$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final /* synthetic */ class AnonymousClass1 implements OnBeforeFinalizeFilterListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ BundleCoordinator $tmp0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener
        public final void onBeforeFinalizeFilter(List list) {
            switch (this.$r8$classId) {
                case 0:
                    BundleCoordinator bundleCoordinator = this.$tmp0;
                    Companion companion = BundleCoordinator.Companion;
                    BundleCoordinator$$ExternalSyntheticLambda0 bundleCoordinator$$ExternalSyntheticLambda0 = new BundleCoordinator$$ExternalSyntheticLambda0();
                    bundleCoordinator$$ExternalSyntheticLambda0.f$0 = bundleCoordinator;
                    VarHandle.storeStoreFence();
                    BundleCoordinator.forEachBundleEntry(list, bundleCoordinator$$ExternalSyntheticLambda0);
                    break;
                default:
                    list.getClass();
                    BundleCoordinator.forEachBundleEntry(list, new BundleCoordinator$bundleCountUpdater$1$$ExternalSyntheticLambda0(0));
                    break;
            }
        }
    }

    public static Unit $r8$lambda$DccN7Ri8bqeN_OjO_i3YX2pyGLM(BundleCoordinator bundleCoordinator, BundleEntry bundleEntry) {
        bundleCoordinator.bundleBarn.inflateBundleEntry(bundleEntry);
        return Unit.INSTANCE;
    }

    static {
        debugBundleAppName = (Build.IS_USERDEBUG || Build.IS_ENG) ? SystemProperties.get("persist.debug.notification_bundle_ui_debug_app_name") : null;
    }

    public BundleCoordinator(BundleBarn bundleBarn, SystemClock systemClock, CoroutineScope coroutineScope, OnboardingAffordanceManager onboardingAffordanceManager, INotificationManager iNotificationManager, Executor executor, Executor executor2, UserTracker userTracker, BroadcastDispatcher broadcastDispatcher) {
        this.bundleBarn = bundleBarn;
        this.systemClock = systemClock;
        this.coroutineScope = coroutineScope;
        this.onboardingAffordanceManager = onboardingAffordanceManager;
        this.notificationManager = iNotificationManager;
        this.mainExecutor = executor;
        this.backgroundExecutor = executor2;
        this.userTracker = userTracker;
        this.broadcastDispatcher = broadcastDispatcher;
        final BundleCoordinator$bundler$1 bundleCoordinator$bundler$1 = new BundleCoordinator$bundler$1("NotifBundler");
        BundleSpec.Companion companion = BundleSpec.Companion;
        bundleCoordinator$bundler$1.bundleSpecs = CollectionsKt__CollectionsKt.mutableListOf(companion.getNEWS(), companion.getSOCIAL_MEDIA(), companion.getPROMOTIONS(), companion.getRECOMMENDED());
        List<BundleSpec> bundleSpecs = bundleCoordinator$bundler$1.getBundleSpecs();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(bundleSpecs, 10));
        Iterator<T> it = bundleSpecs.iterator();
        while (it.hasNext()) {
            arrayList.add(((BundleSpec) it.next()).getKey());
        }
        bundleCoordinator$bundler$1.bundleIds = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        bundleCoordinator$bundler$1.invalidator = new BundleCoordinator$bundler$1$invalidator$1("dynamic bundles");
        new BroadcastReceiver() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.BundleCoordinator$bundler$1$broadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                Object parcelableExtra = intent.getParcelableExtra("android.app.extra.EXTRA_DYNAMIC_BUNDLE", DynamicBundle.class);
                parcelableExtra.getClass();
                DynamicBundle dynamicBundle = (DynamicBundle) parcelableExtra;
                int intExtra = intent.getIntExtra("android.app.extra.EXTRA_DYNAMIC_BUNDLE_MODIFICATION_TYPE", -1);
                if (intExtra == 1) {
                    BundleSpec bundleSpecFromDynamicBundle = BundleSpec.Companion.fromDynamicBundle(dynamicBundle);
                    bundleCoordinator$bundler$1.getBundleSpecs().add(bundleSpecFromDynamicBundle);
                    bundleCoordinator$bundler$1.bundleIds.add(bundleSpecFromDynamicBundle.getKey());
                } else if (intExtra == 3) {
                    BundleSpec bundleSpecFromDynamicBundle2 = BundleSpec.Companion.fromDynamicBundle(dynamicBundle);
                    bundleCoordinator$bundler$1.getBundleSpecs().remove(bundleSpecFromDynamicBundle2);
                    bundleCoordinator$bundler$1.bundleIds.remove(bundleSpecFromDynamicBundle2.getKey());
                }
                bundleCoordinator$bundler$1.invalidator.invalidateList("dynamic bundle list changed");
            }
        };
        VarHandle.storeStoreFence();
        this.bundler = bundleCoordinator$bundler$1;
        this.bundleFilter = new NotifFilter() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.BundleCoordinator$bundleFilter$1
            {
                super("BundleInflateFilter");
            }

            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter
            public final boolean shouldFilterOut(NotificationEntry notificationEntry, long j) {
                BundleEntry bundleOrNull = BundleCoordinator.getBundleOrNull(notificationEntry);
                if (bundleOrNull == null) {
                    BundleCoordinator.Companion companion2 = BundleCoordinator.Companion;
                    String str = BundleCoordinator.TAG;
                    BundleCoordinator$bundleFilter$1$$ExternalSyntheticLambda0 bundleCoordinator$bundleFilter$1$$ExternalSyntheticLambda0 = new BundleCoordinator$bundleFilter$1$$ExternalSyntheticLambda0();
                    bundleCoordinator$bundleFilter$1$$ExternalSyntheticLambda0.f$0 = this;
                    bundleCoordinator$bundleFilter$1$$ExternalSyntheticLambda0.f$1 = notificationEntry;
                    VarHandle.storeStoreFence();
                    companion2.debugBundleLog(str, bundleCoordinator$bundleFilter$1$$ExternalSyntheticLambda0);
                    return false;
                }
                boolean zIsInflated = this.this$0.bundleBarn.isInflated(bundleOrNull);
                BundleCoordinator.Companion companion3 = BundleCoordinator.Companion;
                String str2 = BundleCoordinator.TAG;
                BundleCoordinator$bundleFilter$1$$ExternalSyntheticLambda1 bundleCoordinator$bundleFilter$1$$ExternalSyntheticLambda1 = new BundleCoordinator$bundleFilter$1$$ExternalSyntheticLambda1();
                bundleCoordinator$bundleFilter$1$$ExternalSyntheticLambda1.f$0 = this;
                bundleCoordinator$bundleFilter$1$$ExternalSyntheticLambda1.f$1 = zIsInflated;
                bundleCoordinator$bundleFilter$1$$ExternalSyntheticLambda1.f$2 = bundleOrNull;
                VarHandle.storeStoreFence();
                companion3.debugBundleLog(str2, bundleCoordinator$bundleFilter$1$$ExternalSyntheticLambda1);
                return !zIsInflated;
            }
        };
        int i = 1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        this.bundleCountUpdater = anonymousClass1;
        BundleCoordinator$bundleAppDataUpdater$1 bundleCoordinator$bundleAppDataUpdater$1 = new BundleCoordinator$bundleAppDataUpdater$1(i);
        bundleCoordinator$bundleAppDataUpdater$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.bundleMembershipUpdater = bundleCoordinator$bundleAppDataUpdater$1;
        BundleCoordinator$bundleAppDataUpdater$1 bundleCoordinator$bundleAppDataUpdater$12 = new BundleCoordinator$bundleAppDataUpdater$1(0);
        bundleCoordinator$bundleAppDataUpdater$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.bundleAppDataUpdater = bundleCoordinator$bundleAppDataUpdater$12;
    }

    public static final void debugBundleLog(String str, Function0 function0) {
        Companion.debugBundleLog(str, function0);
    }

    public static void forEachBundleEntry(List list, Function1 function1) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PipelineEntry pipelineEntry = (PipelineEntry) it.next();
            if (pipelineEntry instanceof BundleEntry) {
                function1.invoke(pipelineEntry);
            }
        }
    }

    public static BundleEntry getBundleOrNull(PipelineEntry pipelineEntry) {
        if (pipelineEntry instanceof BundleEntry) {
            return (BundleEntry) pipelineEntry;
        }
        if (!(pipelineEntry instanceof ListEntry)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        PipelineEntry parent = pipelineEntry.getParent();
        if (parent != null) {
            return getBundleOrNull(parent);
        }
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        notifPipeline.setNotifBundler(this.bundler);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnBeforeFinalizeFilterListener(anonymousClass1);
        notifPipeline.addOnBeforeFinalizeFilterListener(this.bundleCountUpdater);
        notifPipeline.addFinalizeFilter(this.bundleFilter);
        notifPipeline.addOnBeforeRenderListListener(this.bundleMembershipUpdater);
        notifPipeline.addOnBeforeRenderListListener(this.bundleAppDataUpdater);
        BundleCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1 bundleCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1 = new BundleCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1("bundle onboarding");
        notifPipeline.addPreRenderInvalidator(bundleCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1);
        BuildersKt.launch$default(this.coroutineScope, null, null, new BundleCoordinator$bindOnboardingAffordanceInvalidator$1(this, bundleCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1, null), 3);
    }

    public final OnBeforeRenderListListener getBundleAppDataUpdater() {
        return this.bundleAppDataUpdater;
    }

    public final OnBeforeFinalizeFilterListener getBundleCountUpdater() {
        return this.bundleCountUpdater;
    }

    public final OnBeforeRenderListListener getBundleMembershipUpdater() {
        return this.bundleMembershipUpdater;
    }

    public final NotifBundler getBundler() {
        return this.bundler;
    }
}
