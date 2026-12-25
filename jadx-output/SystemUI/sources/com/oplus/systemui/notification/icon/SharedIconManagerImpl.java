package com.oplus.systemui.notification.icon;

import android.app.AlarmManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.Looper;
import android.os.SystemProperties;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticOutline0;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.utils.NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.notification.collection.OplusNotificationEntryExImpl;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SharedIconManagerImpl implements SharedIconManager, Dumpable {
    private static final String DEBUG_RECONCILE_HOUR = "debug.sysui.shared_icon_reconcile_hour";
    private static final String DEBUG_RECONCILE_MINUTE = "debug.sysui.shared_icon_reconcile_minute";
    private static final String TAG = "SharedIconManagerImpl";
    private final AlarmManager alarmManager;
    private final CoroutineScope bgManagerScope;
    private final Context context;
    private final Executor mainExecutor;
    private final CommonNotifCollection notifCollection;
    private final NotifPipeline pipeline;
    private final AlarmManager.OnAlarmListener reconcileAlarm;
    private final ScreenLifecycle screenLifecycle;
    public static final Companion Companion = new Companion();
    private static final IntRange VALID_RECONCILE_HOURS = new IntRange(0, 23, 1);
    private static final IntRange VALID_RECONCILE_MINUTES = new IntRange(0, 59, 1);
    private final IconCacheStore notificationStore = new IconCacheStore("notification");
    private final IconCacheStore statusBarStore = new IconCacheStore("statusBar");
    private final Object lock = new Object();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.icon.SharedIconManagerImpl$1, reason: invalid class name */
    public final class AnonymousClass1 implements NotifCollectionListener {
        public /* synthetic */ SharedIconManagerImpl this$0;

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryAdded(NotificationEntry notificationEntry) {
            SharedIconManagerImpl sharedIconManagerImpl = this.this$0;
            sharedIconManagerImpl.trackEntry(sharedIconManagerImpl.notificationStore, notificationEntry, SharedIconKey.Companion.notification(notificationEntry, false));
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
            this.this$0.clearEntry(notificationEntry.getKey());
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryUpdated(NotificationEntry notificationEntry) {
            SharedIconManagerImpl sharedIconManagerImpl = this.this$0;
            sharedIconManagerImpl.trackEntry(sharedIconManagerImpl.notificationStore, notificationEntry, SharedIconKey.Companion.notification(notificationEntry, false));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IconCacheRecord {
        public int cachedIconHeight;
        private Drawable.ConstantState cachedIconState;
        public int cachedIconWidth;
        private CompletableDeferred inFlight;
        public int referenceCount;

        public final int getCachedIconHeight() {
            return this.cachedIconHeight;
        }

        public final Drawable.ConstantState getCachedIconState() {
            return this.cachedIconState;
        }

        public final int getCachedIconWidth() {
            return this.cachedIconWidth;
        }

        public final CompletableDeferred getInFlight() {
            return this.inFlight;
        }

        public final int getReferenceCount() {
            return this.referenceCount;
        }

        public final void setCachedIconHeight(int i) {
            this.cachedIconHeight = i;
        }

        public final void setCachedIconState(Drawable.ConstantState constantState) {
            this.cachedIconState = constantState;
        }

        public final void setCachedIconWidth(int i) {
            this.cachedIconWidth = i;
        }

        public final void setInFlight(CompletableDeferred completableDeferred) {
            this.inFlight = completableDeferred;
        }

        public final void setReferenceCount(int i) {
            this.referenceCount = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IconCacheStore {
        private final String name;
        private final Map<String, SharedIconKey> entryKeys = new LinkedHashMap();
        private final Map<SharedIconKey, IconCacheRecord> records = new LinkedHashMap();

        public IconCacheStore(String str) {
            this.name = str;
        }

        public final Map<String, SharedIconKey> getEntryKeys() {
            return this.entryKeys;
        }

        public final String getName() {
            return this.name;
        }

        public final Map<SharedIconKey, IconCacheRecord> getRecords() {
            return this.records;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InFlightRequest {
        private final CompletableDeferred deferred;
        public final boolean isOwner;
        private final IconCacheRecord record;

        public InFlightRequest(IconCacheRecord iconCacheRecord, CompletableDeferred completableDeferred, boolean z) {
            this.record = iconCacheRecord;
            this.deferred = completableDeferred;
            this.isOwner = z;
        }

        public final IconCacheRecord component1() {
            return this.record;
        }

        public final CompletableDeferred component2() {
            return this.deferred;
        }

        public final InFlightRequest copy(IconCacheRecord iconCacheRecord, CompletableDeferred completableDeferred, boolean z) {
            return new InFlightRequest(iconCacheRecord, completableDeferred, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InFlightRequest)) {
                return false;
            }
            InFlightRequest inFlightRequest = (InFlightRequest) obj;
            return Intrinsics.areEqual(this.record, inFlightRequest.record) && Intrinsics.areEqual(this.deferred, inFlightRequest.deferred) && this.isOwner == inFlightRequest.isOwner;
        }

        public final CompletableDeferred getDeferred() {
            return this.deferred;
        }

        public final IconCacheRecord getRecord() {
            return this.record;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isOwner) + ((this.deferred.hashCode() + (this.record.hashCode() * 31)) * 31);
        }

        public String toString() {
            IconCacheRecord iconCacheRecord = this.record;
            CompletableDeferred completableDeferred = this.deferred;
            StringBuilder sb = new StringBuilder("InFlightRequest(record=");
            sb.append(iconCacheRecord);
            sb.append(", deferred=");
            sb.append(completableDeferred);
            sb.append(", isOwner=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.isOwner);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface SharedIconKey {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes.dex */
        public final class AppIcon implements SharedIconKey {
            private final String packageName;
            public final int userId;

            public AppIcon(int i, String str) {
                this.userId = i;
                this.packageName = str;
            }

            public final String component2() {
                return this.packageName;
            }

            public final AppIcon copy(int i, String str) {
                return new AppIcon(i, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AppIcon)) {
                    return false;
                }
                AppIcon appIcon = (AppIcon) obj;
                return this.userId == appIcon.userId && Intrinsics.areEqual(this.packageName, appIcon.packageName);
            }

            public final String getPackageName() {
                return this.packageName;
            }

            public final int getUserId() {
                return this.userId;
            }

            public final int hashCode() {
                return this.packageName.hashCode() + (Integer.hashCode(this.userId) * 31);
            }

            public String toString() {
                return MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(this.userId, "AppIcon(userId=", ", packageName=", this.packageName, ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes.dex */
        public final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* loaded from: classes4.dex */
            public abstract /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[StatusBarIcon.Type.values().length];
                    try {
                        iArr[StatusBarIcon.Type.NotifSmallIcon.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[StatusBarIcon.Type.PeopleAvatar.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static com.oplus.systemui.notification.icon.SharedIconManagerImpl.SharedIconKey.IconSource fromIcon(android.service.notification.StatusBarNotification r10, android.graphics.drawable.Icon r11) {
                /*
                    r0 = 0
                    if (r11 != 0) goto L4
                    goto L11
                L4:
                    int r1 = r11.getType()
                    r2 = 2
                    if (r1 == r2) goto L26
                    r2 = 4
                    if (r1 == r2) goto L12
                    r2 = 6
                    if (r1 == r2) goto L12
                L11:
                    return r0
                L12:
                    com.oplus.systemui.notification.icon.SharedIconManagerImpl$SharedIconKey$IconSource r3 = new com.oplus.systemui.notification.icon.SharedIconManagerImpl$SharedIconKey$IconSource
                    int r4 = r10.getUserId()
                    int r5 = r11.getType()
                    r7 = 0
                    java.lang.String r8 = r11.getUriString()
                    r6 = 0
                    r3.<init>(r4, r5, r6, r7, r8)
                    return r3
                L26:
                    int r5 = r10.getUserId()
                    int r6 = r11.getType()
                    java.lang.String r1 = r11.getResPackage()
                    if (r1 == 0) goto L40
                    int r2 = r1.length()
                    if (r2 <= 0) goto L3b
                    r0 = r1
                L3b:
                    if (r0 != 0) goto L3e
                    goto L40
                L3e:
                    r7 = r0
                    goto L45
                L40:
                    java.lang.String r0 = r10.getPackageName()
                    goto L3e
                L45:
                    int r8 = r11.getResId()
                    com.oplus.systemui.notification.icon.SharedIconManagerImpl$SharedIconKey$IconSource r4 = new com.oplus.systemui.notification.icon.SharedIconManagerImpl$SharedIconKey$IconSource
                    r9 = 0
                    r4.<init>(r5, r6, r7, r8, r9)
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.icon.SharedIconManagerImpl.SharedIconKey.Companion.fromIcon(android.service.notification.StatusBarNotification, android.graphics.drawable.Icon):com.oplus.systemui.notification.icon.SharedIconManagerImpl$SharedIconKey$IconSource");
            }

            public final SharedIconKey notification(NotificationEntry notificationEntry, boolean z) {
                OplusNotificationEntryEx ex;
                if (z || ((ex = notificationEntry.getEx()) != null && ((OplusNotificationEntryExImpl) ex).useAppIconForSmallIcon())) {
                    return new AppIcon(notificationEntry.getSbn().getUserId(), notificationEntry.getSbn().getPackageName());
                }
                IconSource iconSourceFromIcon = fromIcon(notificationEntry.getSbn(), notificationEntry.getSbn().getNotification().getSmallIcon());
                return iconSourceFromIcon != null ? iconSourceFromIcon : new PerNotification(notificationEntry.getKey());
            }

            public final SharedIconKey statusBar(NotificationEntry notificationEntry, StatusBarIcon statusBarIcon) {
                IconSource iconSourceFromIcon;
                StatusBarIcon.Type type = statusBarIcon.type;
                int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                return i != 1 ? (i == 2 && (iconSourceFromIcon = fromIcon(notificationEntry.getSbn(), statusBarIcon.icon)) != null) ? iconSourceFromIcon : new PerNotification(notificationEntry.getKey()) : notification(notificationEntry, false);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes.dex */
        public final class IconSource implements SharedIconKey {
            public final int iconType;
            public final int resId;
            private final String resPackage;
            private final String uriString;
            public final int userId;

            public IconSource(int i, int i2, String str, int i3, String str2) {
                this.userId = i;
                this.iconType = i2;
                this.resPackage = str;
                this.resId = i3;
                this.uriString = str2;
            }

            public final String component3() {
                return this.resPackage;
            }

            public final String component5() {
                return this.uriString;
            }

            public final IconSource copy(int i, int i2, String str, int i3, String str2) {
                return new IconSource(i, i2, str, i3, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof IconSource)) {
                    return false;
                }
                IconSource iconSource = (IconSource) obj;
                return this.userId == iconSource.userId && this.iconType == iconSource.iconType && Intrinsics.areEqual(this.resPackage, iconSource.resPackage) && this.resId == iconSource.resId && Intrinsics.areEqual(this.uriString, iconSource.uriString);
            }

            public final int getIconType() {
                return this.iconType;
            }

            public final int getResId() {
                return this.resId;
            }

            public final String getResPackage() {
                return this.resPackage;
            }

            public final String getUriString() {
                return this.uriString;
            }

            public final int getUserId() {
                return this.userId;
            }

            public final int hashCode() {
                int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.iconType, Integer.hashCode(this.userId) * 31, 31);
                String str = this.resPackage;
                int iM2 = MonoSpline$$ExternalSyntheticOutline0.m(this.resId, (iM + (str == null ? 0 : str.hashCode())) * 31, 31);
                String str2 = this.uriString;
                return iM2 + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                String str = this.resPackage;
                String str2 = this.uriString;
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("IconSource(userId=", this.userId, this.iconType, ", iconType=", ", resPackage=");
                ConstraintWidget$$ExternalSyntheticOutline0.m(this.resId, str, ", resId=", ", uriString=", sbM);
                return DebugInfo$$ExternalSyntheticOutline0.m(sbM, str2, ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes8.dex */
        public final class PerNotification implements SharedIconKey {
            private final String notificationKey;

            public PerNotification(String str) {
                this.notificationKey = str;
            }

            public final String component1() {
                return this.notificationKey;
            }

            public final PerNotification copy(String str) {
                return new PerNotification(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof PerNotification) && Intrinsics.areEqual(this.notificationKey, ((PerNotification) obj).notificationKey);
            }

            public final String getNotificationKey() {
                return this.notificationKey;
            }

            public final int hashCode() {
                return this.notificationKey.hashCode();
            }

            public String toString() {
                return Bundler$$ExternalSyntheticOutline0.m("PerNotification(notificationKey=", this.notificationKey, ")");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.icon.SharedIconManagerImpl$getOrLoad$1, reason: invalid class name and case insensitive filesystem */
    final class C21151 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C21151(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            SharedIconManagerImpl sharedIconManagerImpl = SharedIconManagerImpl.this;
            Companion companion = SharedIconManagerImpl.Companion;
            return sharedIconManagerImpl.getOrLoad(null, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.icon.SharedIconManagerImpl$getOrLoad$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ SharedIconKey $key;
        final /* synthetic */ Function2 $loader;
        final /* synthetic */ InFlightRequest $request;
        final /* synthetic */ IconCacheStore $store;
        Object L$0;
        int label;
        final /* synthetic */ SharedIconManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(InFlightRequest inFlightRequest, SharedIconManagerImpl sharedIconManagerImpl, IconCacheStore iconCacheStore, SharedIconKey sharedIconKey, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$request = inFlightRequest;
            this.this$0 = sharedIconManagerImpl;
            this.$store = iconCacheStore;
            this.$key = sharedIconKey;
            this.$loader = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.$request, this.this$0, this.$store, this.$key, this.$loader, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x00f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:96:0x00b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:98:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 282
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.icon.SharedIconManagerImpl.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.icon.SharedIconManagerImpl$getSharedNotificationIcon$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ NotificationEntry $entry;
        final /* synthetic */ SharedIconKey $key;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NotificationEntry notificationEntry, SharedIconKey sharedIconKey, Continuation continuation) {
            super(2, continuation);
            this.$entry = notificationEntry;
            this.$key = sharedIconKey;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = SharedIconManagerImpl.this.new AnonymousClass2(this.$entry, this.$key, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((IconCacheRecord) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IconCacheRecord iconCacheRecord = (IconCacheRecord) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SharedIconManagerImpl sharedIconManagerImpl = SharedIconManagerImpl.this;
            NotificationEntry notificationEntry = this.$entry;
            SharedIconKey sharedIconKey = this.$key;
            this.L$0 = SpillingKt.nullOutSpilledVariable(iconCacheRecord);
            this.label = 1;
            Object objAccess$loadNotificationIcon = SharedIconManagerImpl.access$loadNotificationIcon(sharedIconManagerImpl, notificationEntry, sharedIconKey, iconCacheRecord, this);
            return objAccess$loadNotificationIcon == coroutine_suspended ? coroutine_suspended : objAccess$loadNotificationIcon;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.icon.SharedIconManagerImpl$getSharedStatusBarIcon$2, reason: invalid class name and case insensitive filesystem */
    final class C21162 extends SuspendLambda implements Function2 {
        final /* synthetic */ NotificationEntry $entry;
        final /* synthetic */ SharedIconKey $key;
        final /* synthetic */ StatusBarIcon $statusBarIcon;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21162(NotificationEntry notificationEntry, StatusBarIcon statusBarIcon, SharedIconKey sharedIconKey, Continuation continuation) {
            super(2, continuation);
            this.$entry = notificationEntry;
            this.$statusBarIcon = statusBarIcon;
            this.$key = sharedIconKey;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C21162 c21162 = SharedIconManagerImpl.this.new C21162(this.$entry, this.$statusBarIcon, this.$key, continuation);
            c21162.L$0 = obj;
            return c21162;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21162) create((IconCacheRecord) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IconCacheRecord iconCacheRecord = (IconCacheRecord) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SharedIconManagerImpl sharedIconManagerImpl = SharedIconManagerImpl.this;
            NotificationEntry notificationEntry = this.$entry;
            Icon icon = this.$statusBarIcon.icon;
            SharedIconKey sharedIconKey = this.$key;
            this.L$0 = SpillingKt.nullOutSpilledVariable(iconCacheRecord);
            this.label = 1;
            Object objAccess$loadStatusBarIcon = SharedIconManagerImpl.access$loadStatusBarIcon(sharedIconManagerImpl, notificationEntry, icon, sharedIconKey, iconCacheRecord, this);
            return objAccess$loadStatusBarIcon == coroutine_suspended ? coroutine_suspended : objAccess$loadStatusBarIcon;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.icon.SharedIconManagerImpl$loadIconSafely$1, reason: invalid class name and case insensitive filesystem */
    final class C21171 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C21171(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            SharedIconManagerImpl sharedIconManagerImpl = SharedIconManagerImpl.this;
            Companion companion = SharedIconManagerImpl.Companion;
            return sharedIconManagerImpl.loadIconSafely(null, null, null, null, this);
        }
    }

    public SharedIconManagerImpl(Context context, CommonNotifCollection commonNotifCollection, DumpManager dumpManager, AlarmManager alarmManager, Executor executor, CoroutineScope coroutineScope, ScreenLifecycle screenLifecycle, NotifPipeline notifPipeline) {
        this.context = context;
        this.notifCollection = commonNotifCollection;
        this.alarmManager = alarmManager;
        this.mainExecutor = executor;
        this.bgManagerScope = coroutineScope;
        this.screenLifecycle = screenLifecycle;
        this.pipeline = notifPipeline;
        SharedIconManagerImpl$reconcileAlarm$1 sharedIconManagerImpl$reconcileAlarm$1 = new SharedIconManagerImpl$reconcileAlarm$1();
        sharedIconManagerImpl$reconcileAlarm$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.reconcileAlarm = sharedIconManagerImpl$reconcileAlarm$1;
        dumpManager.registerDumpable(TAG, this);
        scheduleNextReconcile();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        commonNotifCollection.addCollectionListener(anonymousClass1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c0, code lost:
    
        if (r10 == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$loadNotificationIcon(com.oplus.systemui.notification.icon.SharedIconManagerImpl r6, com.android.systemui.statusbar.notification.collection.NotificationEntry r7, com.oplus.systemui.notification.icon.SharedIconManagerImpl.SharedIconKey r8, com.oplus.systemui.notification.icon.SharedIconManagerImpl.IconCacheRecord r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r6.getClass()
            boolean r0 = r10 instanceof com.oplus.systemui.notification.icon.SharedIconManagerImpl$loadNotificationIcon$1
            if (r0 == 0) goto L16
            r0 = r10
            com.oplus.systemui.notification.icon.SharedIconManagerImpl$loadNotificationIcon$1 r0 = (com.oplus.systemui.notification.icon.SharedIconManagerImpl$loadNotificationIcon$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.oplus.systemui.notification.icon.SharedIconManagerImpl$loadNotificationIcon$1 r0 = new com.oplus.systemui.notification.icon.SharedIconManagerImpl$loadNotificationIcon$1
            r0.<init>(r6, r10)
        L1b:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L59
            if (r2 == r4) goto L49
            if (r2 != r3) goto L43
            java.lang.Object r7 = r0.L$3
            android.graphics.drawable.Drawable r7 = (android.graphics.drawable.Drawable) r7
            java.lang.Object r7 = r0.L$2
            r9 = r7
            com.oplus.systemui.notification.icon.SharedIconManagerImpl$IconCacheRecord r9 = (com.oplus.systemui.notification.icon.SharedIconManagerImpl.IconCacheRecord) r9
            java.lang.Object r7 = r0.L$1
            r8 = r7
            com.oplus.systemui.notification.icon.SharedIconManagerImpl$SharedIconKey r8 = (com.oplus.systemui.notification.icon.SharedIconManagerImpl.SharedIconKey) r8
            java.lang.Object r7 = r0.L$0
            com.android.systemui.statusbar.notification.collection.NotificationEntry r7 = (com.android.systemui.statusbar.notification.collection.NotificationEntry) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lc3
        L43:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r5
        L49:
            java.lang.Object r6 = r0.L$2
            com.oplus.systemui.notification.icon.SharedIconManagerImpl$IconCacheRecord r6 = (com.oplus.systemui.notification.icon.SharedIconManagerImpl.IconCacheRecord) r6
            java.lang.Object r6 = r0.L$1
            com.oplus.systemui.notification.icon.SharedIconManagerImpl$SharedIconKey r6 = (com.oplus.systemui.notification.icon.SharedIconManagerImpl.SharedIconKey) r6
            java.lang.Object r6 = r0.L$0
            com.android.systemui.statusbar.notification.collection.NotificationEntry r6 = (com.android.systemui.statusbar.notification.collection.NotificationEntry) r6
            kotlin.ResultKt.throwOnFailure(r10)
            return r10
        L59:
            kotlin.ResultKt.throwOnFailure(r10)
            boolean r10 = r8 instanceof com.oplus.systemui.notification.icon.SharedIconManagerImpl.SharedIconKey.AppIcon
            if (r10 == 0) goto L8a
            java.lang.Class<com.android.systemui.statusbar.notification.collection.NotificationResolverEx> r6 = com.android.systemui.statusbar.notification.collection.NotificationResolverEx.class
            com.android.systemui.DependencyEx r10 = com.android.systemui.DependencyEx.sDependency
            java.lang.Object r6 = r10.getDependency(r6)
            com.android.systemui.statusbar.notification.collection.NotificationResolverEx r6 = (com.android.systemui.statusbar.notification.collection.NotificationResolverEx) r6
            android.service.notification.StatusBarNotification r10 = r7.getSbn()
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$2 = r7
            r0.label = r4
            java.lang.Object r6 = r6.getPackageIconForNotification(r10, r0)
            if (r6 != r1) goto L89
            goto Lc2
        L89:
            return r6
        L8a:
            android.service.notification.StatusBarNotification r10 = r7.getSbn()
            android.app.Notification r10 = r10.getNotification()
            android.graphics.drawable.Icon r10 = r10.getSmallIcon()
            if (r10 == 0) goto Ld2
            android.content.Context r2 = r6.context
            android.graphics.drawable.Drawable r10 = r10.loadDrawable(r2)
            if (r10 != 0) goto La1
            goto Ld2
        La1:
            kotlinx.coroutines.CoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getDefault()
            com.oplus.systemui.notification.icon.SharedIconManagerImpl$loadNotificationIcon$normalized$1 r4 = new com.oplus.systemui.notification.icon.SharedIconManagerImpl$loadNotificationIcon$normalized$1
            r4.<init>(r6, r10, r5)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r0.L$3 = r7
            r0.label = r3
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0)
            if (r10 != r1) goto Lc3
        Lc2:
            return r1
        Lc3:
            android.graphics.drawable.Drawable r10 = (android.graphics.drawable.Drawable) r10
            if (r10 != 0) goto Lc8
            goto Ld2
        Lc8:
            com.oplus.systemui.notification.icon.SharedIconManagerImpl$IconCacheStore r7 = r6.notificationStore
            r6.cacheLoadedIconIfActive(r7, r8, r9, r10)
            android.graphics.drawable.Drawable r6 = copyDrawable(r10)
            return r6
        Ld2:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.icon.SharedIconManagerImpl.access$loadNotificationIcon(com.oplus.systemui.notification.icon.SharedIconManagerImpl, com.android.systemui.statusbar.notification.collection.NotificationEntry, com.oplus.systemui.notification.icon.SharedIconManagerImpl$SharedIconKey, com.oplus.systemui.notification.icon.SharedIconManagerImpl$IconCacheRecord, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x008e, code lost:
    
        if (r13 == r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00aa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$loadStatusBarIcon(com.oplus.systemui.notification.icon.SharedIconManagerImpl r8, com.android.systemui.statusbar.notification.collection.NotificationEntry r9, android.graphics.drawable.Icon r10, com.oplus.systemui.notification.icon.SharedIconManagerImpl.SharedIconKey r11, com.oplus.systemui.notification.icon.SharedIconManagerImpl.IconCacheRecord r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.icon.SharedIconManagerImpl.access$loadStatusBarIcon(com.oplus.systemui.notification.icon.SharedIconManagerImpl, com.android.systemui.statusbar.notification.collection.NotificationEntry, android.graphics.drawable.Icon, com.oplus.systemui.notification.icon.SharedIconManagerImpl$SharedIconKey, com.oplus.systemui.notification.icon.SharedIconManagerImpl$IconCacheRecord, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003f, code lost:
    
        if (r3.getHeight() == r0) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.graphics.drawable.Drawable access$normalize(com.oplus.systemui.notification.icon.SharedIconManagerImpl r12, android.graphics.drawable.Drawable r13) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.icon.SharedIconManagerImpl.access$normalize(com.oplus.systemui.notification.icon.SharedIconManagerImpl, android.graphics.drawable.Drawable):android.graphics.drawable.Drawable");
    }

    public static final void access$reconcileCache(SharedIconManagerImpl sharedIconManagerImpl) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Collection<NotificationEntry> allNotifs = sharedIconManagerImpl.notifCollection.getAllNotifs();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = allNotifs.iterator();
        while (it.hasNext()) {
            String key = ((NotificationEntry) it.next()).getKey();
            if (key != null) {
                arrayList.add(key);
            }
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
        synchronized (sharedIconManagerImpl.lock) {
            releaseStaleEntriesLocked(sharedIconManagerImpl.notificationStore, set);
            releaseStaleEntriesLocked(sharedIconManagerImpl.statusBarStore, set);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0.m(jCurrentTimeMillis2, "reconcile cache cost=", "ms", "SharedIconManagerImpl-->"));
        }
    }

    public static Drawable copyDrawable(Drawable drawable) {
        Drawable.ConstantState constantState;
        Drawable drawableNewDrawable;
        Drawable drawableMutate;
        if (drawable != null && (constantState = drawable.getConstantState()) != null && (drawableNewDrawable = constantState.newDrawable()) != null && (drawableMutate = drawableNewDrawable.mutate()) != null) {
            return drawableMutate;
        }
        if (drawable == null) {
            return null;
        }
        LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, "copyDrawable failed, use original drawable", null, 8);
        return drawable;
    }

    private final int getNotificationIconSize() {
        return DeviceUtil.dp2px(this.context, 32.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getStatusBarIconSize() {
        return this.context.getResources().getDimensionPixelSize(R.dimen.notification_round_rect_icon_zoom_size);
    }

    private final float getStatusBarRadiusFraction() throws Resources.NotFoundException {
        int dimensionPixelOffset = this.context.getResources().getDimensionPixelOffset(R.dimen.notification_header_icon_size);
        int dimensionPixelOffset2 = this.context.getResources().getDimensionPixelOffset(R.dimen.status_bar_notification_icon_radius);
        if (dimensionPixelOffset == 0) {
            return 0.0f;
        }
        return dimensionPixelOffset2 / dimensionPixelOffset;
    }

    public static void releaseKeyReferenceLocked(IconCacheStore iconCacheStore, SharedIconKey sharedIconKey) {
        IconCacheRecord iconCacheRecord = iconCacheStore.getRecords().get(sharedIconKey);
        if (iconCacheRecord == null) {
            return;
        }
        if (iconCacheRecord.getReferenceCount() > 0) {
            iconCacheRecord.setReferenceCount(iconCacheRecord.getReferenceCount() - 1);
        }
        if (iconCacheRecord.getReferenceCount() == 0 && iconCacheStore.getRecords().get(sharedIconKey) == iconCacheRecord) {
            iconCacheStore.getRecords().remove(sharedIconKey);
            CompletableDeferred inFlight = iconCacheRecord.getInFlight();
            if (inFlight != null) {
                ((CompletableDeferredImpl) inFlight).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(null);
            }
        }
    }

    public static void releaseStaleEntriesLocked(IconCacheStore iconCacheStore, Set set) {
        Set<String> setKeySet = iconCacheStore.getEntryKeys().keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (!set.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            SharedIconKey sharedIconKeyRemove = iconCacheStore.getEntryKeys().remove((String) obj2);
            if (sharedIconKeyRemove != null) {
                releaseKeyReferenceLocked(iconCacheStore, sharedIconKeyRemove);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void cacheLoadedIconIfActive(com.oplus.systemui.notification.icon.SharedIconManagerImpl.IconCacheStore r5, com.oplus.systemui.notification.icon.SharedIconManagerImpl.SharedIconKey r6, com.oplus.systemui.notification.icon.SharedIconManagerImpl.IconCacheRecord r7, android.graphics.drawable.Drawable r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof android.graphics.drawable.BitmapDrawable
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r8
            android.graphics.drawable.BitmapDrawable r0 = (android.graphics.drawable.BitmapDrawable) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 == 0) goto L32
            android.graphics.Bitmap r0 = r0.getBitmap()
            if (r0 == 0) goto L32
            boolean r0 = r0.isRecycled()
            r2 = 1
            if (r0 != r2) goto L32
            java.lang.String r4 = "Notification"
            java.lang.String r5 = "SharedIconManagerImpl"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "skip caching recycled icon, key="
            r7.<init>(r8)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r7 = 8
            com.oplusos.systemui.common.util.LogUtil.w$default(r4, r5, r6, r1, r7)
            return
        L32:
            android.graphics.drawable.Drawable$ConstantState r0 = r8.getConstantState()
            if (r0 != 0) goto L39
            goto L93
        L39:
            boolean r2 = r8 instanceof android.graphics.drawable.BitmapDrawable
            if (r2 == 0) goto L41
            r2 = r8
            android.graphics.drawable.BitmapDrawable r2 = (android.graphics.drawable.BitmapDrawable) r2
            goto L42
        L41:
            r2 = r1
        L42:
            if (r2 == 0) goto L5f
            android.graphics.Bitmap r2 = r2.getBitmap()
            if (r2 == 0) goto L5f
            int r8 = r2.getWidth()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            int r2 = r2.getHeight()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            kotlin.Pair r8 = kotlin.TuplesKt.to(r8, r2)
            goto L91
        L5f:
            int r2 = r8.getIntrinsicWidth()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            if (r2 <= 0) goto L6a
            goto L6b
        L6a:
            r3 = r1
        L6b:
            if (r3 == 0) goto L90
            int r2 = r3.intValue()
            int r8 = r8.getIntrinsicHeight()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
            if (r8 <= 0) goto L7c
            goto L7d
        L7c:
            r3 = r1
        L7d:
            if (r3 == 0) goto L90
            int r8 = r3.intValue()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            kotlin.Pair r8 = kotlin.TuplesKt.to(r2, r8)
            goto L91
        L90:
            r8 = r1
        L91:
            if (r8 != 0) goto L94
        L93:
            return
        L94:
            java.lang.Object r4 = r4.lock
            monitor-enter(r4)
            if (r7 == 0) goto Lcf
            int r2 = r7.getReferenceCount()     // Catch: java.lang.Throwable -> Laa
            if (r2 <= 0) goto Lac
            java.util.Map r5 = r5.getRecords()     // Catch: java.lang.Throwable -> Laa
            java.lang.Object r5 = r5.get(r6)     // Catch: java.lang.Throwable -> Laa
            if (r5 != r7) goto Lac
            goto Lad
        Laa:
            r5 = move-exception
            goto Lcd
        Lac:
            r7 = r1
        Lad:
            if (r7 == 0) goto Lcf
            r7.setCachedIconState(r0)     // Catch: java.lang.Throwable -> Laa
            java.lang.Object r5 = r8.getFirst()     // Catch: java.lang.Throwable -> Laa
            java.lang.Number r5 = (java.lang.Number) r5     // Catch: java.lang.Throwable -> Laa
            int r5 = r5.intValue()     // Catch: java.lang.Throwable -> Laa
            r7.setCachedIconWidth(r5)     // Catch: java.lang.Throwable -> Laa
            java.lang.Object r5 = r8.getSecond()     // Catch: java.lang.Throwable -> Laa
            java.lang.Number r5 = (java.lang.Number) r5     // Catch: java.lang.Throwable -> Laa
            int r5 = r5.intValue()     // Catch: java.lang.Throwable -> Laa
            r7.setCachedIconHeight(r5)     // Catch: java.lang.Throwable -> Laa
            goto Lcf
        Lcd:
            monitor-exit(r4)
            throw r5
        Lcf:
            monitor-exit(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.icon.SharedIconManagerImpl.cacheLoadedIconIfActive(com.oplus.systemui.notification.icon.SharedIconManagerImpl$IconCacheStore, com.oplus.systemui.notification.icon.SharedIconManagerImpl$SharedIconKey, com.oplus.systemui.notification.icon.SharedIconManagerImpl$IconCacheRecord, android.graphics.drawable.Drawable):void");
    }

    @Override // com.oplus.systemui.notification.icon.SharedIconManager
    public void clearEntry(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        IconCacheStore iconCacheStore = this.notificationStore;
        synchronized (this.lock) {
            SharedIconKey sharedIconKeyRemove = iconCacheStore.getEntryKeys().remove(str);
            if (sharedIconKeyRemove != null) {
                releaseKeyReferenceLocked(iconCacheStore, sharedIconKeyRemove);
            }
        }
        IconCacheStore iconCacheStore2 = this.statusBarStore;
        synchronized (this.lock) {
            SharedIconKey sharedIconKeyRemove2 = iconCacheStore2.getEntryKeys().remove(str);
            if (sharedIconKeyRemove2 != null) {
                releaseKeyReferenceLocked(iconCacheStore2, sharedIconKeyRemove2);
            }
        }
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            printWriter.println("SharedIconManagerImpl: not running on the main thread");
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (NotificationEntry notificationEntry : this.pipeline.getAllNotifsSorted()) {
            String key = notificationEntry.getKey();
            if (key != null) {
                linkedHashSet.add(key);
            }
            List<NotificationEntry> attachedNotifChildren = notificationEntry.getAttachedNotifChildren();
            if (attachedNotifChildren != null) {
                Iterator<T> it = attachedNotifChildren.iterator();
                while (it.hasNext()) {
                    String key2 = ((NotificationEntry) it.next()).getKey();
                    if (key2 != null) {
                        linkedHashSet.add(key2);
                    }
                }
            }
        }
        List list = CollectionsKt___CollectionsKt.toList(linkedHashSet);
        synchronized (this.lock) {
            printWriter.println("SharedIconManagerImpl:");
            dumpStore(printWriter, this.notificationStore, list);
            printWriter.println();
            dumpStore(printWriter, this.statusBarStore, list);
            printWriter.println();
            printWriter.println(" dimens: notificationIcon=" + getNotificationIconSize() + "px (32.0dp), statusBarIcon=" + getStatusBarIconSize() + "px");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0249 A[LOOP:4: B:95:0x0243->B:97:0x0249, LOOP_END] */
    /* JADX WARN: Type inference failed for: r8v10, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r9v17, types: [com.oplus.systemui.utils.OplusContrastColorUtil] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dumpStore(java.io.PrintWriter r17, com.oplus.systemui.notification.icon.SharedIconManagerImpl.IconCacheStore r18, java.util.List r19) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.icon.SharedIconManagerImpl.dumpStore(java.io.PrintWriter, com.oplus.systemui.notification.icon.SharedIconManagerImpl$IconCacheStore, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getOrLoad(com.oplus.systemui.notification.icon.SharedIconManagerImpl.IconCacheStore r14, com.oplus.systemui.notification.icon.SharedIconManagerImpl.SharedIconKey r15, kotlin.jvm.functions.Function2 r16, kotlin.coroutines.Continuation r17) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.icon.SharedIconManagerImpl.getOrLoad(com.oplus.systemui.notification.icon.SharedIconManagerImpl$IconCacheStore, com.oplus.systemui.notification.icon.SharedIconManagerImpl$SharedIconKey, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.systemui.notification.icon.SharedIconManager
    public Object getSharedNotificationIcon(NotificationEntry notificationEntry, boolean z, Continuation continuation) {
        SharedIconKey sharedIconKeyNotification = SharedIconKey.Companion.notification(notificationEntry, z);
        if (!z) {
            trackEntry(this.notificationStore, notificationEntry, sharedIconKeyNotification);
        }
        return getOrLoad(this.notificationStore, sharedIconKeyNotification, new AnonymousClass2(notificationEntry, sharedIconKeyNotification, null), continuation);
    }

    @Override // com.oplus.systemui.notification.icon.SharedIconManager
    public Object getSharedStatusBarIcon(StatusBarNotification statusBarNotification, StatusBarIcon statusBarIcon, Continuation continuation) {
        NotificationEntry entry = this.notifCollection.getEntry(statusBarNotification.getKey());
        if (entry == null) {
            return null;
        }
        SharedIconKey sharedIconKeyStatusBar = SharedIconKey.Companion.statusBar(entry, statusBarIcon);
        trackEntry(this.statusBarStore, entry, sharedIconKeyStatusBar);
        return getOrLoad(this.statusBarStore, sharedIconKeyStatusBar, new C21162(entry, statusBarIcon, sharedIconKeyStatusBar, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadIconSafely(com.oplus.systemui.notification.icon.SharedIconManagerImpl.IconCacheStore r5, com.oplus.systemui.notification.icon.SharedIconManagerImpl.SharedIconKey r6, com.oplus.systemui.notification.icon.SharedIconManagerImpl.IconCacheRecord r7, kotlin.jvm.functions.Function2 r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof com.oplus.systemui.notification.icon.SharedIconManagerImpl.C21171
            if (r0 == 0) goto L13
            r0 = r9
            com.oplus.systemui.notification.icon.SharedIconManagerImpl$loadIconSafely$1 r0 = (com.oplus.systemui.notification.icon.SharedIconManagerImpl.C21171) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.notification.icon.SharedIconManagerImpl$loadIconSafely$1 r0 = new com.oplus.systemui.notification.icon.SharedIconManagerImpl$loadIconSafely$1
            r0.<init>(r9)
        L18:
            java.lang.Object r4 = r0.result
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L43
            if (r1 != r3) goto L3d
            java.lang.Object r5 = r0.L$3
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r5 = r0.L$2
            com.oplus.systemui.notification.icon.SharedIconManagerImpl$IconCacheRecord r5 = (com.oplus.systemui.notification.icon.SharedIconManagerImpl.IconCacheRecord) r5
            java.lang.Object r5 = r0.L$1
            r6 = r5
            com.oplus.systemui.notification.icon.SharedIconManagerImpl$SharedIconKey r6 = (com.oplus.systemui.notification.icon.SharedIconManagerImpl.SharedIconKey) r6
            java.lang.Object r5 = r0.L$0
            com.oplus.systemui.notification.icon.SharedIconManagerImpl$IconCacheStore r5 = (com.oplus.systemui.notification.icon.SharedIconManagerImpl.IconCacheStore) r5
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> L3b java.util.concurrent.CancellationException -> L92
            goto L5f
        L3b:
            r4 = move-exception
            goto L62
        L3d:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            return r2
        L43:
            kotlin.ResultKt.throwOnFailure(r4)
            r0.L$0 = r5     // Catch: java.lang.Exception -> L3b java.util.concurrent.CancellationException -> L92
            r0.L$1 = r6     // Catch: java.lang.Exception -> L3b java.util.concurrent.CancellationException -> L92
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Exception -> L3b java.util.concurrent.CancellationException -> L92
            r0.L$2 = r4     // Catch: java.lang.Exception -> L3b java.util.concurrent.CancellationException -> L92
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.lang.Exception -> L3b java.util.concurrent.CancellationException -> L92
            r0.L$3 = r4     // Catch: java.lang.Exception -> L3b java.util.concurrent.CancellationException -> L92
            r0.label = r3     // Catch: java.lang.Exception -> L3b java.util.concurrent.CancellationException -> L92
            java.lang.Object r4 = r8.invoke(r7, r0)     // Catch: java.lang.Exception -> L3b java.util.concurrent.CancellationException -> L92
            if (r4 != r9) goto L5f
            return r9
        L5f:
            android.graphics.drawable.Drawable r4 = (android.graphics.drawable.Drawable) r4     // Catch: java.lang.Exception -> L3b java.util.concurrent.CancellationException -> L92
            return r4
        L62:
            java.lang.String r5 = r5.getName()
            java.lang.String r4 = r4.getMessage()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "load "
            r7.<init>(r8)
            r7.append(r5)
            java.lang.String r5 = " failed, key="
            r7.append(r5)
            r7.append(r6)
            java.lang.String r5 = ": "
            r7.append(r5)
            r7.append(r4)
            java.lang.String r4 = r7.toString()
            r5 = 8
            java.lang.String r6 = "Notification"
            java.lang.String r7 = "SharedIconManagerImpl"
            com.oplusos.systemui.common.util.LogUtil.w$default(r6, r7, r4, r2, r5)
            return r2
        L92:
            r4 = move-exception
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.icon.SharedIconManagerImpl.loadIconSafely(com.oplus.systemui.notification.icon.SharedIconManagerImpl$IconCacheStore, com.oplus.systemui.notification.icon.SharedIconManagerImpl$SharedIconKey, com.oplus.systemui.notification.icon.SharedIconManagerImpl$IconCacheRecord, kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void scheduleNextReconcile() {
        Integer numValueOf = Integer.valueOf(SystemProperties.getInt(DEBUG_RECONCILE_HOUR, 3));
        int iIntValue = numValueOf.intValue();
        IntRange intRange = VALID_RECONCILE_HOURS;
        int first = intRange.getFirst();
        Integer num = null;
        if (iIntValue > intRange.getLast() || first > iIntValue) {
            numValueOf = null;
        }
        int iIntValue2 = numValueOf != null ? numValueOf.intValue() : 3;
        Integer numValueOf2 = Integer.valueOf(SystemProperties.getInt(DEBUG_RECONCILE_MINUTE, 0));
        int iIntValue3 = numValueOf2.intValue();
        IntRange intRange2 = VALID_RECONCILE_MINUTES;
        int first2 = intRange2.getFirst();
        if (iIntValue3 <= intRange2.getLast() && first2 <= iIntValue3) {
            num = numValueOf2;
        }
        int iIntValue4 = num != null ? num.intValue() : 0;
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = (Calendar) calendar.clone();
        calendar2.set(11, iIntValue2);
        calendar2.set(12, iIntValue4);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        if (calendar2.getTimeInMillis() <= calendar.getTimeInMillis()) {
            calendar2.add(6, 1);
        }
        this.alarmManager.setExactAndAllowWhileIdle(0, calendar2.getTimeInMillis(), TAG, this.mainExecutor, this.reconcileAlarm);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Date time = calendar2.getTime();
            StringBuilder sb = new StringBuilder("schedule cache reconcile at=");
            sb.append(time);
            sb.append(" hour=");
            sb.append(iIntValue2);
            sb.append(" minute=");
            MobileInputLogger$$ExternalSyntheticOutline0.m(iIntValue4, "SharedIconManagerImpl-->", "SystemUi--Notification", sb);
        }
    }

    public final void trackEntry(IconCacheStore iconCacheStore, NotificationEntry notificationEntry, SharedIconKey sharedIconKey) {
        String key = notificationEntry.getKey();
        if (key.length() != 0 && this.notifCollection.getEntry(key) == notificationEntry) {
            synchronized (this.lock) {
                try {
                    SharedIconKey sharedIconKeyPut = iconCacheStore.getEntryKeys().put(key, sharedIconKey);
                    if (Intrinsics.areEqual(sharedIconKeyPut, sharedIconKey)) {
                        return;
                    }
                    Map<SharedIconKey, IconCacheRecord> records = iconCacheStore.getRecords();
                    IconCacheRecord iconCacheRecord = records.get(sharedIconKey);
                    if (iconCacheRecord == null) {
                        iconCacheRecord = new IconCacheRecord();
                        records.put(sharedIconKey, iconCacheRecord);
                    }
                    IconCacheRecord iconCacheRecord2 = iconCacheRecord;
                    iconCacheRecord2.setReferenceCount(iconCacheRecord2.getReferenceCount() + 1);
                    if (sharedIconKeyPut != null) {
                        releaseKeyReferenceLocked(iconCacheStore, sharedIconKeyPut);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
