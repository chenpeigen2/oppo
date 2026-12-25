package com.android.systemui.util.settings;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Trace;
import android.provider.Settings;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.dagger.SystemUIModule$$ExternalSyntheticLambda0;
import com.android.systemui.util.settings.SettingsProxy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface UserSettingsProxy extends SettingsProxy {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.UserSettingsProxy$registerContentObserverAsync$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ContentObserver $settingsObserver;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Uri uri, ContentObserver contentObserver, Continuation continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$settingsObserver = contentObserver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSettingsProxy.this.new AnonymousClass1(this.$uri, this.$settingsObserver, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            UserSettingsProxy userSettingsProxy = UserSettingsProxy.this;
            userSettingsProxy.registerContentObserverForUserSync(this.$uri, this.$settingsObserver, userSettingsProxy.getUserId());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.UserSettingsProxy$registerContentObserverAsync$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $notifyForDescendants;
        final /* synthetic */ ContentObserver $settingsObserver;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Uri uri, boolean z, ContentObserver contentObserver, Continuation continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$notifyForDescendants = z;
            this.$settingsObserver = contentObserver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSettingsProxy.this.new AnonymousClass2(this.$uri, this.$notifyForDescendants, this.$settingsObserver, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            UserSettingsProxy userSettingsProxy = UserSettingsProxy.this;
            userSettingsProxy.registerContentObserverForUserSync(this.$uri, this.$notifyForDescendants, this.$settingsObserver, userSettingsProxy.getUserId());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.UserSettingsProxy$registerContentObserverForUserAsync$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C17471 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        final /* synthetic */ ContentObserver $settingsObserver;
        final /* synthetic */ int $userHandle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17471(String str, ContentObserver contentObserver, int i, Continuation continuation) {
            super(2, continuation);
            this.$name = str;
            this.$settingsObserver = contentObserver;
            this.$userHandle = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSettingsProxy.this.new C17471(this.$name, this.$settingsObserver, this.$userHandle, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17471) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            try {
                UserSettingsProxy userSettingsProxy = UserSettingsProxy.this;
                userSettingsProxy.registerContentObserverForUserSync(userSettingsProxy.getUriFor(this.$name), this.$settingsObserver, this.$userHandle);
                return Unit.INSTANCE;
            } catch (SecurityException e) {
                throw new SecurityException(FileProvider$$ExternalSyntheticOutline0.m("registerContentObserverForUserAsync-A, name: ", this.$name), e);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.UserSettingsProxy$registerContentObserverForUserAsync$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C17482 extends SuspendLambda implements Function2 {
        final /* synthetic */ ContentObserver $settingsObserver;
        final /* synthetic */ Uri $uri;
        final /* synthetic */ int $userHandle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17482(Uri uri, ContentObserver contentObserver, int i, Continuation continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$settingsObserver = contentObserver;
            this.$userHandle = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSettingsProxy.this.new C17482(this.$uri, this.$settingsObserver, this.$userHandle, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17482) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            try {
                UserSettingsProxy.this.registerContentObserverForUserSync(this.$uri, this.$settingsObserver, this.$userHandle);
                return Unit.INSTANCE;
            } catch (SecurityException e) {
                throw new SecurityException(FileProvider$$ExternalSyntheticOutline0.m(this.$uri, "registerContentObserverForUserAsync-B, uri: "), e);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.UserSettingsProxy$registerContentObserverForUserAsync$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Runnable $registered;
        final /* synthetic */ ContentObserver $settingsObserver;
        final /* synthetic */ Uri $uri;
        final /* synthetic */ int $userHandle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Uri uri, ContentObserver contentObserver, int i, Runnable runnable, Continuation continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$settingsObserver = contentObserver;
            this.$userHandle = i;
            this.$registered = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSettingsProxy.this.new AnonymousClass3(this.$uri, this.$settingsObserver, this.$userHandle, this.$registered, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            try {
                UserSettingsProxy.this.registerContentObserverForUserSync(this.$uri, this.$settingsObserver, this.$userHandle);
                this.$registered.run();
                return Unit.INSTANCE;
            } catch (SecurityException e) {
                throw new SecurityException(FileProvider$$ExternalSyntheticOutline0.m(this.$uri, "registerContentObserverForUserAsync-C, uri: "), e);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.UserSettingsProxy$registerContentObserverForUserAsync$4, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        final /* synthetic */ boolean $notifyForDescendants;
        final /* synthetic */ ContentObserver $settingsObserver;
        final /* synthetic */ int $userHandle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(String str, boolean z, ContentObserver contentObserver, int i, Continuation continuation) {
            super(2, continuation);
            this.$name = str;
            this.$notifyForDescendants = z;
            this.$settingsObserver = contentObserver;
            this.$userHandle = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSettingsProxy.this.new AnonymousClass4(this.$name, this.$notifyForDescendants, this.$settingsObserver, this.$userHandle, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            try {
                UserSettingsProxy userSettingsProxy = UserSettingsProxy.this;
                userSettingsProxy.registerContentObserverForUserSync(userSettingsProxy.getUriFor(this.$name), this.$notifyForDescendants, this.$settingsObserver, this.$userHandle);
                return Unit.INSTANCE;
            } catch (SecurityException e) {
                throw new SecurityException(FileProvider$$ExternalSyntheticOutline0.m("registerContentObserverForUserAsync-D, name: ", this.$name), e);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.UserSettingsProxy$registerContentObserverForUserAsync$5, reason: invalid class name */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $notifyForDescendants;
        final /* synthetic */ ContentObserver $settingsObserver;
        final /* synthetic */ Uri $uri;
        final /* synthetic */ int $userHandle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(Uri uri, boolean z, ContentObserver contentObserver, int i, Continuation continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$notifyForDescendants = z;
            this.$settingsObserver = contentObserver;
            this.$userHandle = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSettingsProxy.this.new AnonymousClass5(this.$uri, this.$notifyForDescendants, this.$settingsObserver, this.$userHandle, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            try {
                UserSettingsProxy.this.registerContentObserverForUserSync(this.$uri, this.$notifyForDescendants, this.$settingsObserver, this.$userHandle);
                return Unit.INSTANCE;
            } catch (SecurityException e) {
                throw new SecurityException(FileProvider$$ExternalSyntheticOutline0.m(this.$uri, "registerContentObserverForUserAsync-E, uri: "), e);
            }
        }
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Object executeOnSettingsScopeDispatcher(String str, Function0 function0, Continuation continuation) {
        return super.executeOnSettingsScopeDispatcher(str, function0, continuation);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    default boolean getBool(String str, boolean z) {
        return getBoolForUser(str, z, getUserId());
    }

    default boolean getBoolForUser(String str, boolean z, int i) {
        return getIntForUser(str, z ? 1 : 0, i) != 0;
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* synthetic */ ContentResolver getContentResolver();

    SettingsProxy.CurrentUserIdProvider getCurrentUserProvider();

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default float getFloat(String str) {
        return super.getFloat(str);
    }

    default float getFloatForUser(String str, float f, int i) {
        return SettingsProxy.Companion.parseFloat(getStringForUser(str, i), f);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    default int getInt(String str, int i) {
        return getIntForUser(str, i, getUserId());
    }

    default int getIntForUser(String str, int i) throws Settings.SettingNotFoundException {
        String stringForUser = getStringForUser(str, i);
        if (stringForUser == null) {
            throw new Settings.SettingNotFoundException(str);
        }
        try {
            return Integer.parseInt(stringForUser);
        } catch (NumberFormatException unused) {
            throw new Settings.SettingNotFoundException(str);
        }
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default long getLong(String str) {
        return super.getLong(str);
    }

    default long getLongForUser(String str, long j, int i) {
        return SettingsProxy.Companion.parseLongOrUseDefault(getStringForUser(str, i), j);
    }

    default int getRealUserHandle(int i) {
        return i != -2 ? i : ((SystemUIModule$$ExternalSyntheticLambda0) getCurrentUserProvider()).f$0.getUserId();
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* synthetic */ CoroutineScope getSettingsScope();

    @Override // com.android.systemui.util.settings.SettingsProxy
    default String getString(String str) {
        return getStringForUser(str, getUserId());
    }

    String getStringForUser(String str, int i);

    default String getStringForUser(String str, String str2, int i) {
        String stringForUser = getStringForUser(str, i);
        return stringForUser == null ? str2 : stringForUser;
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* synthetic */ Uri getUriFor(String str);

    default int getUserId() {
        return getContentResolver().getUserId();
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    default boolean putBool(String str, boolean z) {
        return putBoolForUser(str, z, getUserId());
    }

    default boolean putBoolForUser(String str, boolean z, int i) {
        return putIntForUser(str, z ? 1 : 0, i);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default boolean putFloat(String str, float f) {
        return super.putFloat(str, f);
    }

    default boolean putFloatForUser(String str, float f, int i) {
        return putStringForUser(str, String.valueOf(f), i);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    default boolean putInt(String str, int i) {
        return putIntForUser(str, i, getUserId());
    }

    default boolean putIntForUser(String str, int i, int i2) {
        return putStringForUser(str, String.valueOf(i), i2);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default boolean putLong(String str, long j) {
        return super.putLong(str, j);
    }

    default boolean putLongForUser(String str, long j, int i) {
        return putStringForUser(str, String.valueOf(j), i);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    default boolean putString(String str, String str2) {
        return putStringForUser(str, str2, getUserId());
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* synthetic */ boolean putString(String str, String str2, String str3, boolean z);

    boolean putString(String str, String str2, boolean z);

    boolean putStringForUser(String str, String str2, int i);

    boolean putStringForUser(String str, String str2, String str3, boolean z, int i, boolean z2);

    @Override // com.android.systemui.util.settings.SettingsProxy
    default Object registerContentObserver(Uri uri, boolean z, ContentObserver contentObserver, Continuation continuation) {
        UserSettingsProxy$$ExternalSyntheticLambda2 userSettingsProxy$$ExternalSyntheticLambda2 = new UserSettingsProxy$$ExternalSyntheticLambda2();
        userSettingsProxy$$ExternalSyntheticLambda2.f$0 = this;
        userSettingsProxy$$ExternalSyntheticLambda2.f$1 = uri;
        userSettingsProxy$$ExternalSyntheticLambda2.f$2 = z;
        userSettingsProxy$$ExternalSyntheticLambda2.f$3 = contentObserver;
        VarHandle.storeStoreFence();
        Object objExecuteOnSettingsScopeDispatcher = executeOnSettingsScopeDispatcher("registerContentObserver-B", userSettingsProxy$$ExternalSyntheticLambda2, continuation);
        return objExecuteOnSettingsScopeDispatcher == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteOnSettingsScopeDispatcher : Unit.INSTANCE;
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    default Job registerContentObserverAsync(Uri uri, boolean z, ContentObserver contentObserver) {
        return CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverAsync-B", null, null, new AnonymousClass2(uri, z, contentObserver, null), 6);
    }

    default Object registerContentObserverForUser(String str, boolean z, ContentObserver contentObserver, int i, Continuation continuation) {
        UserSettingsProxy$$ExternalSyntheticLambda0 userSettingsProxy$$ExternalSyntheticLambda0 = new UserSettingsProxy$$ExternalSyntheticLambda0(0);
        userSettingsProxy$$ExternalSyntheticLambda0.f$0 = this;
        userSettingsProxy$$ExternalSyntheticLambda0.f$1 = str;
        userSettingsProxy$$ExternalSyntheticLambda0.f$2 = z;
        userSettingsProxy$$ExternalSyntheticLambda0.f$3 = contentObserver;
        userSettingsProxy$$ExternalSyntheticLambda0.f$4 = i;
        VarHandle.storeStoreFence();
        Object objExecuteOnSettingsScopeDispatcher = executeOnSettingsScopeDispatcher("registerContentObserverForUser-C", userSettingsProxy$$ExternalSyntheticLambda0, continuation);
        return objExecuteOnSettingsScopeDispatcher == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteOnSettingsScopeDispatcher : Unit.INSTANCE;
    }

    default Job registerContentObserverForUserAsync(Uri uri, ContentObserver contentObserver, int i, Runnable runnable) {
        return CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverForUserAsync-C", null, null, new AnonymousClass3(uri, contentObserver, i, runnable, null), 6);
    }

    default void registerContentObserverForUserSync(Uri uri, boolean z, ContentObserver contentObserver, int i) {
        String str;
        if (Trace.isTagEnabled(4096L)) {
            str = "USP#registerObserver#[" + uri + "]";
        } else {
            str = null;
        }
        boolean z2 = str != null;
        if (z2) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            getContentResolver().registerContentObserver(uri, z, contentObserver, getRealUserHandle(i));
        } finally {
            if (z2) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    default void registerContentObserverSync(Uri uri, ContentObserver contentObserver) {
        registerContentObserverForUserSync(uri, contentObserver, getUserId());
    }

    default void setUserId(int i) {
        throw new UnsupportedOperationException("userId cannot be set in interface, use setter from an implementation instead.");
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Object unregisterContentObserver(ContentObserver contentObserver, Continuation continuation) {
        return super.unregisterContentObserver(contentObserver, continuation);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job unregisterContentObserverAsync(ContentObserver contentObserver) {
        return super.unregisterContentObserverAsync(contentObserver);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default void unregisterContentObserverSync(ContentObserver contentObserver) {
        super.unregisterContentObserverSync(contentObserver);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default float getFloat(String str, float f) {
        return super.getFloat(str, f);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default long getLong(String str, long j) {
        return super.getLong(str, j);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default void registerContentObserverSync(String str, boolean z, ContentObserver contentObserver) {
        super.registerContentObserverSync(str, z, contentObserver);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    default boolean getBool(String str) {
        return getBoolForUser(str, getUserId());
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    default int getInt(String str) {
        return getIntForUser(str, getUserId());
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default void registerContentObserverSync(String str, ContentObserver contentObserver) {
        super.registerContentObserverSync(str, contentObserver);
    }

    default boolean getBoolForUser(String str, int i) {
        return getIntForUser(str, i) != 0;
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    default void registerContentObserverSync(Uri uri, boolean z, ContentObserver contentObserver) {
        registerContentObserverForUserSync(uri, z, contentObserver, getUserId());
    }

    default float getFloatForUser(String str, int i) {
        return SettingsProxy.Companion.parseFloatOrThrow(str, getStringForUser(str, i));
    }

    default long getLongForUser(String str, int i) {
        return SettingsProxy.Companion.parseLongOrThrow(str, getStringForUser(str, i));
    }

    default int getIntForUser(String str, int i, int i2) {
        String stringForUser = getStringForUser(str, i2);
        if (stringForUser != null) {
            try {
                return Integer.parseInt(stringForUser);
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(Uri uri, boolean z, ContentObserver contentObserver, Runnable runnable) {
        return super.registerContentObserverAsync(uri, z, contentObserver, runnable);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(String str, ContentObserver contentObserver) {
        return super.registerContentObserverAsync(str, contentObserver);
    }

    default Job registerContentObserverForUserAsync(Uri uri, ContentObserver contentObserver, int i) {
        return CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverForUserAsync-B", null, null, new C17482(uri, contentObserver, i, null), 6);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(String str, ContentObserver contentObserver, Runnable runnable) {
        return super.registerContentObserverAsync(str, contentObserver, runnable);
    }

    default Job registerContentObserverForUserAsync(String str, ContentObserver contentObserver, int i) {
        return CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverForUserAsync-A", null, null, new C17471(str, contentObserver, i, null), 6);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(String str, boolean z, ContentObserver contentObserver) {
        return super.registerContentObserverAsync(str, z, contentObserver);
    }

    default void registerContentObserverForUserAsync(String str, boolean z, ContentObserver contentObserver, int i) {
        CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverForUserAsync-D", null, null, new AnonymousClass4(str, z, contentObserver, i, null), 6);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(String str, boolean z, ContentObserver contentObserver, Runnable runnable) {
        return super.registerContentObserverAsync(str, z, contentObserver, runnable);
    }

    default Job registerContentObserverForUserAsync(Uri uri, boolean z, ContentObserver contentObserver, int i) {
        return CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverForUserAsync-E", null, null, new AnonymousClass5(uri, z, contentObserver, i, null), 6);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    default Job registerContentObserverAsync(Uri uri, ContentObserver contentObserver) {
        return CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverAsync-A", null, null, new AnonymousClass1(uri, contentObserver, null), 6);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(Uri uri, ContentObserver contentObserver, Runnable runnable) {
        return super.registerContentObserverAsync(uri, contentObserver, runnable);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Object registerContentObserver(String str, boolean z, ContentObserver contentObserver, Continuation continuation) {
        return super.registerContentObserver(str, z, contentObserver, continuation);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    default Object registerContentObserver(Uri uri, ContentObserver contentObserver, Continuation continuation) {
        UserSettingsProxy$$ExternalSyntheticLambda3 userSettingsProxy$$ExternalSyntheticLambda3 = new UserSettingsProxy$$ExternalSyntheticLambda3();
        userSettingsProxy$$ExternalSyntheticLambda3.f$0 = this;
        userSettingsProxy$$ExternalSyntheticLambda3.f$1 = uri;
        userSettingsProxy$$ExternalSyntheticLambda3.f$2 = contentObserver;
        VarHandle.storeStoreFence();
        Object objExecuteOnSettingsScopeDispatcher = executeOnSettingsScopeDispatcher("registerContentObserver-A", userSettingsProxy$$ExternalSyntheticLambda3, continuation);
        return objExecuteOnSettingsScopeDispatcher == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteOnSettingsScopeDispatcher : Unit.INSTANCE;
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Object registerContentObserver(String str, ContentObserver contentObserver, Continuation continuation) {
        return super.registerContentObserver(str, contentObserver, continuation);
    }

    default Object registerContentObserverForUser(Uri uri, ContentObserver contentObserver, int i, Continuation continuation) {
        UserSettingsProxy$$ExternalSyntheticLambda4 userSettingsProxy$$ExternalSyntheticLambda4 = new UserSettingsProxy$$ExternalSyntheticLambda4(1);
        userSettingsProxy$$ExternalSyntheticLambda4.f$0 = this;
        userSettingsProxy$$ExternalSyntheticLambda4.f$1 = uri;
        userSettingsProxy$$ExternalSyntheticLambda4.f$2 = contentObserver;
        userSettingsProxy$$ExternalSyntheticLambda4.f$3 = i;
        VarHandle.storeStoreFence();
        Object objExecuteOnSettingsScopeDispatcher = executeOnSettingsScopeDispatcher("registerContentObserverForUser-B", userSettingsProxy$$ExternalSyntheticLambda4, continuation);
        return objExecuteOnSettingsScopeDispatcher == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteOnSettingsScopeDispatcher : Unit.INSTANCE;
    }

    default Object registerContentObserverForUser(String str, ContentObserver contentObserver, int i, Continuation continuation) {
        UserSettingsProxy$$ExternalSyntheticLambda4 userSettingsProxy$$ExternalSyntheticLambda4 = new UserSettingsProxy$$ExternalSyntheticLambda4(0);
        userSettingsProxy$$ExternalSyntheticLambda4.f$0 = this;
        userSettingsProxy$$ExternalSyntheticLambda4.f$1 = str;
        userSettingsProxy$$ExternalSyntheticLambda4.f$2 = contentObserver;
        userSettingsProxy$$ExternalSyntheticLambda4.f$3 = i;
        VarHandle.storeStoreFence();
        Object objExecuteOnSettingsScopeDispatcher = executeOnSettingsScopeDispatcher("registerContentObserverForUser-A", userSettingsProxy$$ExternalSyntheticLambda4, continuation);
        return objExecuteOnSettingsScopeDispatcher == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteOnSettingsScopeDispatcher : Unit.INSTANCE;
    }

    default Object registerContentObserverForUser(Uri uri, boolean z, ContentObserver contentObserver, int i, Continuation continuation) {
        UserSettingsProxy$$ExternalSyntheticLambda0 userSettingsProxy$$ExternalSyntheticLambda0 = new UserSettingsProxy$$ExternalSyntheticLambda0(1);
        userSettingsProxy$$ExternalSyntheticLambda0.f$0 = this;
        userSettingsProxy$$ExternalSyntheticLambda0.f$1 = uri;
        userSettingsProxy$$ExternalSyntheticLambda0.f$2 = z;
        userSettingsProxy$$ExternalSyntheticLambda0.f$3 = contentObserver;
        userSettingsProxy$$ExternalSyntheticLambda0.f$4 = i;
        VarHandle.storeStoreFence();
        Object objExecuteOnSettingsScopeDispatcher = executeOnSettingsScopeDispatcher("registerContentObserverForUser-D", userSettingsProxy$$ExternalSyntheticLambda0, continuation);
        return objExecuteOnSettingsScopeDispatcher == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteOnSettingsScopeDispatcher : Unit.INSTANCE;
    }

    default void registerContentObserverForUserSync(Uri uri, ContentObserver contentObserver, int i) {
        registerContentObserverForUserSync(uri, false, contentObserver, i);
    }

    default void registerContentObserverForUserSync(String str, boolean z, ContentObserver contentObserver, int i) {
        registerContentObserverForUserSync(getUriFor(str), z, contentObserver, i);
    }

    default void registerContentObserverForUserSync(String str, ContentObserver contentObserver, int i) {
        registerContentObserverForUserSync(getUriFor(str), contentObserver, i);
    }
}
