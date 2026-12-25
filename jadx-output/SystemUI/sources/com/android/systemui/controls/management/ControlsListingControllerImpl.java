package com.android.systemui.controls.management;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.UserHandle;
import android.util.IndentingPrintWriter;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.annotations.VisibleForTesting;
import com.android.settingslib.applications.ServiceListing;
import com.android.systemui.Dumpable;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.ActivityTaskManagerProxy;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ControlsListingControllerImpl implements ControlsListingController, Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ControlsListingControllerImpl";
    private final ActivityTaskManagerProxy activityTaskManagerProxy;
    private List<? extends ControlsServiceInfo> availableServices;
    private final Executor backgroundExecutor;
    private final CopyOnWriteArraySet<ControlsListingController.ControlsListingCallback> callbacks;
    private final Context context;
    public int currentUserId;
    private final FeatureFlags featureFlags;
    private ServiceListing serviceListing;
    private final Function1 serviceListingBuilder;
    private final ServiceListing.Callback serviceListingCallback;
    private AtomicInteger userChangeInProgress;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.management.ControlsListingControllerImpl$1, reason: invalid class name */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1, ControlsListingControllerImplKt.class, "createServiceListing", "createServiceListing(Landroid/content/Context;)Lcom/android/settingslib/applications/ServiceListing;", 1);
        }

        /* JADX WARN: Type inference failed for: r7v4, types: [com.android.settingslib.applications.ServiceListing$2] */
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ServiceListing.Builder builder = new ServiceListing.Builder((Context) obj);
            builder.setIntentAction("android.service.controls.ControlsProviderService");
            builder.setPermission("android.permission.BIND_CONTROLS");
            builder.setNoun("Controls Provider");
            builder.setSetting("controls_providers");
            builder.setTag("controls_providers");
            builder.setAddDeviceLockedFlags(true);
            Context context = builder.mContext;
            String str = builder.mTag;
            String str2 = builder.mSetting;
            String str3 = builder.mIntentAction;
            String str4 = builder.mPermission;
            String str5 = builder.mNoun;
            boolean z = builder.mAddDeviceLockedFlags;
            Predicate predicate = builder.mValidator;
            final ServiceListing serviceListing = new ServiceListing();
            serviceListing.mEnabledServices = new HashSet();
            serviceListing.mCallbacks = new ArrayList();
            serviceListing.isGetMultiService = false;
            serviceListing.mUserInfoIds = new ArrayList();
            serviceListing.mPackageReceiver = new BroadcastReceiver
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0054: IPUT 
                  (wrap:??:0x0051: CONSTRUCTOR (r9v7 'serviceListing' com.android.settingslib.applications.ServiceListing A[DONT_INLINE]) A[MD:(com.android.settingslib.applications.ServiceListing):void (m), WRAPPED] call: com.android.settingslib.applications.ServiceListing.2.<init>(com.android.settingslib.applications.ServiceListing):void type: CONSTRUCTOR)
                  (r9v7 'serviceListing' com.android.settingslib.applications.ServiceListing)
                 com.android.settingslib.applications.ServiceListing.mPackageReceiver com.android.settingslib.applications.ServiceListing$2 in method: com.android.systemui.controls.management.ControlsListingControllerImpl.1.invoke(java.lang.Object):java.lang.Object, file: classes3.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: com.android.settingslib.applications.ServiceListing.2.<init>(com.android.settingslib.applications.ServiceListing):void, class status: GENERATED_AND_UNLOADED
                	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:291)
                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:829)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:487)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                	... 15 more
                */
            /*
                this = this;
                android.content.Context r9 = (android.content.Context) r9
                com.android.settingslib.applications.ServiceListing$Builder r8 = new com.android.settingslib.applications.ServiceListing$Builder
                r8.<init>(r9)
                java.lang.String r9 = "android.service.controls.ControlsProviderService"
                r8.setIntentAction(r9)
                java.lang.String r9 = "android.permission.BIND_CONTROLS"
                r8.setPermission(r9)
                java.lang.String r9 = "Controls Provider"
                r8.setNoun(r9)
                java.lang.String r9 = "controls_providers"
                r8.setSetting(r9)
                r8.setTag(r9)
                r9 = 1
                r8.setAddDeviceLockedFlags(r9)
                com.android.settingslib.applications.ServiceListing r9 = new com.android.settingslib.applications.ServiceListing
                android.content.Context r0 = r8.mContext
                java.lang.String r1 = r8.mTag
                java.lang.String r2 = r8.mSetting
                java.lang.String r3 = r8.mIntentAction
                java.lang.String r4 = r8.mPermission
                java.lang.String r5 = r8.mNoun
                boolean r6 = r8.mAddDeviceLockedFlags
                java.util.function.Predicate r8 = r8.mValidator
                r9.<init>()
                java.util.HashSet r7 = new java.util.HashSet
                r7.<init>()
                r9.mEnabledServices = r7
                java.util.ArrayList r7 = new java.util.ArrayList
                r7.<init>()
                r9.mCallbacks = r7
                r7 = 0
                r9.isGetMultiService = r7
                java.util.ArrayList r7 = new java.util.ArrayList
                r7.<init>()
                r9.mUserInfoIds = r7
                com.android.settingslib.applications.ServiceListing$2 r7 = new com.android.settingslib.applications.ServiceListing$2
                r7.<init>()
                r9.mPackageReceiver = r7
                android.content.ContentResolver r7 = r0.getContentResolver()
                r9.mContentResolver = r7
                r9.mContext = r0
                r9.mTag = r1
                r9.mSetting = r2
                r9.mIntentAction = r3
                r9.mPermission = r4
                r9.mNoun = r5
                r9.mAddDeviceLockedFlags = r6
                r9.mValidator = r8
                java.lang.invoke.VarHandle.storeStoreFence()
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.controls.management.ControlsListingControllerImpl.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.management.ControlsListingControllerImpl$addCallback$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public final class RunnableC13051 implements Runnable {
        public /* synthetic */ ControlsListingController.ControlsListingCallback $listener;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ControlsListingControllerImpl this$0;

        public /* synthetic */ RunnableC13051(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    int i = this.this$0.userChangeInProgress.get();
                    ControlsListingControllerImpl controlsListingControllerImpl = this.this$0;
                    if (i <= 0) {
                        List<ControlsServiceInfo> currentServices = controlsListingControllerImpl.getCurrentServices();
                        ExifInterface$$ExternalSyntheticOutline1.m(currentServices.size(), "Subscribing callback, service count: ", ControlsListingControllerImpl.TAG);
                        this.this$0.callbacks.add(this.$listener);
                        this.$listener.onServicesUpdated(currentServices);
                        break;
                    } else {
                        controlsListingControllerImpl.addCallback(this.$listener);
                        break;
                    }
                default:
                    Log.d(ControlsListingControllerImpl.TAG, "Unsubscribing callback");
                    this.this$0.callbacks.remove(this.$listener);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.management.ControlsListingControllerImpl$changeUser$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC13061 implements Runnable {
        public /* synthetic */ Object $newUser;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ControlsListingControllerImpl this$0;

        public /* synthetic */ RunnableC13061(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    if (this.this$0.userChangeInProgress.decrementAndGet() == 0) {
                        this.this$0.currentUserId = ((UserHandle) this.$newUser).getIdentifier();
                        Context contextCreateContextAsUser = this.this$0.context.createContextAsUser((UserHandle) this.$newUser, 0);
                        ControlsListingControllerImpl controlsListingControllerImpl = this.this$0;
                        controlsListingControllerImpl.serviceListing = (ServiceListing) controlsListingControllerImpl.serviceListingBuilder.invoke(contextCreateContextAsUser);
                        ServiceListing serviceListing = this.this$0.serviceListing;
                        serviceListing.mCallbacks.add(this.this$0.serviceListingCallback);
                        this.this$0.serviceListing.setListening(true);
                        this.this$0.serviceListing.reload();
                        break;
                    }
                    break;
                default:
                    if (this.this$0.userChangeInProgress.get() <= 0) {
                        this.this$0.updateServices((List) this.$newUser);
                        break;
                    }
                    break;
            }
        }
    }

    @VisibleForTesting
    public ControlsListingControllerImpl(Context context, Executor executor, Function1 function1, UserTracker userTracker, ActivityTaskManagerProxy activityTaskManagerProxy, DumpManager dumpManager, FeatureFlags featureFlags) {
        this.context = context;
        this.backgroundExecutor = executor;
        this.serviceListingBuilder = function1;
        this.userTracker = userTracker;
        this.activityTaskManagerProxy = activityTaskManagerProxy;
        this.featureFlags = featureFlags;
        this.serviceListing = (ServiceListing) function1.invoke(context);
        this.callbacks = new CopyOnWriteArraySet<>();
        this.availableServices = CollectionsKt__CollectionsKt.emptyList();
        this.userChangeInProgress = new AtomicInteger(0);
        this.currentUserId = userTracker.getUserId();
        ControlsListingControllerImpl$serviceListingCallback$1 controlsListingControllerImpl$serviceListingCallback$1 = new ControlsListingControllerImpl$serviceListingCallback$1();
        controlsListingControllerImpl$serviceListingCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.serviceListingCallback = controlsListingControllerImpl$serviceListingCallback$1;
        Log.d(TAG, "Initializing");
        dumpManager.registerNormalDumpable(TAG, this);
        this.serviceListing.mCallbacks.add(controlsListingControllerImpl$serviceListingCallback$1);
        this.serviceListing.setListening(true);
        this.serviceListing.reload();
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void addCallback(ControlsListingController.ControlsListingCallback controlsListingCallback) {
        Executor executor = this.backgroundExecutor;
        RunnableC13051 runnableC13051 = new RunnableC13051(0);
        runnableC13051.this$0 = this;
        runnableC13051.$listener = controlsListingCallback;
        VarHandle.storeStoreFence();
        executor.execute(runnableC13051);
    }

    @Override // com.android.systemui.controls.management.ControlsListingController, com.android.systemui.util.UserAwareController
    public void changeUser(UserHandle userHandle) {
        this.userChangeInProgress.incrementAndGet();
        this.serviceListing.setListening(false);
        Executor executor = this.backgroundExecutor;
        RunnableC13061 runnableC13061 = new RunnableC13061(0);
        runnableC13061.this$0 = this;
        runnableC13061.$newUser = userHandle;
        VarHandle.storeStoreFence();
        executor.execute(runnableC13061);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("ControlsListingController:");
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        if (indentingPrintWriterAsIndenting != null) {
            indentingPrintWriterAsIndenting.increaseIndent();
        }
        indentingPrintWriterAsIndenting.println("Callbacks: " + this.callbacks);
        indentingPrintWriterAsIndenting.println("Services: " + getCurrentServices());
        indentingPrintWriterAsIndenting.decreaseIndent();
    }

    public final void forceReload() {
        List listQueryIntentServicesAsUser = this.context.getPackageManager().queryIntentServicesAsUser(new Intent("android.service.controls.ControlsProviderService"), PackageManager.ResolveInfoFlags.of(786564L), this.userTracker.getUserHandle());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listQueryIntentServicesAsUser, 10));
        Iterator it = listQueryIntentServicesAsUser.iterator();
        while (it.hasNext()) {
            arrayList.add(new ControlsServiceInfo(this.userTracker.getUserContext(), ((ResolveInfo) it.next()).serviceInfo));
        }
        updateServices(arrayList);
    }

    @Override // com.android.systemui.controls.management.ControlsListingController
    public CharSequence getAppLabel(ComponentName componentName) {
        Object next;
        Iterator<T> it = this.availableServices.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((ControlsServiceInfo) next).componentName, componentName)) {
                break;
            }
        }
        ControlsServiceInfo controlsServiceInfo = (ControlsServiceInfo) next;
        if (controlsServiceInfo != null) {
            return controlsServiceInfo.loadLabel();
        }
        return null;
    }

    @Override // com.android.systemui.controls.management.ControlsListingController
    public List<ControlsServiceInfo> getCurrentServices() {
        List<? extends ControlsServiceInfo> list = this.availableServices;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ControlsServiceInfo) it.next()).copy());
        }
        return arrayList;
    }

    @Override // com.android.systemui.controls.management.ControlsListingController, com.android.systemui.util.UserAwareController
    public int getCurrentUserId() {
        return this.currentUserId;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void removeCallback(ControlsListingController.ControlsListingCallback controlsListingCallback) {
        Executor executor = this.backgroundExecutor;
        RunnableC13051 runnableC13051 = new RunnableC13051(1);
        runnableC13051.this$0 = this;
        runnableC13051.$listener = controlsListingCallback;
        VarHandle.storeStoreFence();
        executor.execute(runnableC13051);
    }

    public final void updateServices(List list) {
        if (this.activityTaskManagerProxy.supportsMultiWindow(this.context)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((ControlsServiceInfo) it.next()).resolvePanelActivity();
            }
        }
        if (list.equals(this.availableServices)) {
            return;
        }
        this.availableServices = list;
        Iterator<T> it2 = this.callbacks.iterator();
        while (it2.hasNext()) {
            ((ControlsListingController.ControlsListingCallback) it2.next()).onServicesUpdated(getCurrentServices());
        }
    }

    public ControlsListingControllerImpl(Context context, Executor executor, UserTracker userTracker, ActivityTaskManagerProxy activityTaskManagerProxy, DumpManager dumpManager, FeatureFlags featureFlags) {
        this(context, executor, AnonymousClass1.INSTANCE, userTracker, activityTaskManagerProxy, dumpManager, featureFlags);
    }
}
