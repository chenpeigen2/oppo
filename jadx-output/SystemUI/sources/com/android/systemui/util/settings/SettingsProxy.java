package com.android.systemui.util.settings;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Trace;
import android.provider.Settings;
import com.android.app.tracing.TraceUtilsKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface SettingsProxy {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final float parseFloat(String str, float f) {
            if (str != null) {
                try {
                    return Float.parseFloat(str);
                } catch (NumberFormatException unused) {
                }
            }
            return f;
        }

        public final float parseFloatOrThrow(String str, String str2) throws Settings.SettingNotFoundException {
            if (str2 == null) {
                throw new Settings.SettingNotFoundException(str);
            }
            try {
                return Float.parseFloat(str2);
            } catch (NumberFormatException unused) {
                throw new Settings.SettingNotFoundException(str);
            }
        }

        public final long parseLongOrThrow(String str, String str2) throws Settings.SettingNotFoundException {
            if (str2 == null) {
                throw new Settings.SettingNotFoundException(str);
            }
            try {
                return Long.parseLong(str2);
            } catch (NumberFormatException unused) {
                throw new Settings.SettingNotFoundException(str);
            }
        }

        public final long parseLongOrUseDefault(String str, long j) {
            if (str != null) {
                try {
                    return Long.parseLong(str);
                } catch (NumberFormatException unused) {
                }
            }
            return j;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface CurrentUserIdProvider {
        int getUserId();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.SettingsProxy$executeOnSettingsScopeDispatcher$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SettingsProxy.executeOnSettingsScopeDispatcher$suspendImpl(SettingsProxy.this, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.SettingsProxy$executeOnSettingsScopeDispatcher$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0 $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function0 function0, Continuation continuation) {
            super(2, continuation);
            this.$block = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$block, continuation);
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
            this.$block.invoke();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.SettingsProxy$registerContentObserverAsync$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C17441 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        final /* synthetic */ ContentObserver $settingsObserver;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17441(String str, ContentObserver contentObserver, Continuation continuation) {
            super(2, continuation);
            this.$name = str;
            this.$settingsObserver = contentObserver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SettingsProxy.this.new C17441(this.$name, this.$settingsObserver, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17441) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SettingsProxy settingsProxy = SettingsProxy.this;
            settingsProxy.registerContentObserverSync(settingsProxy.getUriFor(this.$name), this.$settingsObserver);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.SettingsProxy$registerContentObserverAsync$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17452 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        final /* synthetic */ Runnable $registered;
        final /* synthetic */ ContentObserver $settingsObserver;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17452(String str, ContentObserver contentObserver, Runnable runnable, Continuation continuation) {
            super(2, continuation);
            this.$name = str;
            this.$settingsObserver = contentObserver;
            this.$registered = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SettingsProxy.this.new C17452(this.$name, this.$settingsObserver, this.$registered, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17452) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SettingsProxy settingsProxy = SettingsProxy.this;
            settingsProxy.registerContentObserverSync(settingsProxy.getUriFor(this.$name), this.$settingsObserver);
            this.$registered.run();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.SettingsProxy$registerContentObserverAsync$3, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ ContentObserver $settingsObserver;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Uri uri, ContentObserver contentObserver, Continuation continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$settingsObserver = contentObserver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SettingsProxy.this.new AnonymousClass3(this.$uri, this.$settingsObserver, continuation);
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
            SettingsProxy.this.registerContentObserverSync(this.$uri, this.$settingsObserver);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.SettingsProxy$registerContentObserverAsync$4, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ Runnable $registered;
        final /* synthetic */ ContentObserver $settingsObserver;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Uri uri, ContentObserver contentObserver, Runnable runnable, Continuation continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$settingsObserver = contentObserver;
            this.$registered = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SettingsProxy.this.new AnonymousClass4(this.$uri, this.$settingsObserver, this.$registered, continuation);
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
            SettingsProxy.this.registerContentObserverSync(this.$uri, this.$settingsObserver);
            this.$registered.run();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.SettingsProxy$registerContentObserverAsync$5, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        final /* synthetic */ boolean $notifyForDescendants;
        final /* synthetic */ ContentObserver $settingsObserver;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(String str, boolean z, ContentObserver contentObserver, Continuation continuation) {
            super(2, continuation);
            this.$name = str;
            this.$notifyForDescendants = z;
            this.$settingsObserver = contentObserver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SettingsProxy.this.new AnonymousClass5(this.$name, this.$notifyForDescendants, this.$settingsObserver, continuation);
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
            SettingsProxy settingsProxy = SettingsProxy.this;
            settingsProxy.registerContentObserverSync(settingsProxy.getUriFor(this.$name), this.$notifyForDescendants, this.$settingsObserver);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.SettingsProxy$registerContentObserverAsync$6, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass6 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        final /* synthetic */ boolean $notifyForDescendants;
        final /* synthetic */ Runnable $registered;
        final /* synthetic */ ContentObserver $settingsObserver;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(String str, boolean z, ContentObserver contentObserver, Runnable runnable, Continuation continuation) {
            super(2, continuation);
            this.$name = str;
            this.$notifyForDescendants = z;
            this.$settingsObserver = contentObserver;
            this.$registered = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SettingsProxy.this.new AnonymousClass6(this.$name, this.$notifyForDescendants, this.$settingsObserver, this.$registered, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SettingsProxy settingsProxy = SettingsProxy.this;
            settingsProxy.registerContentObserverSync(settingsProxy.getUriFor(this.$name), this.$notifyForDescendants, this.$settingsObserver);
            this.$registered.run();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.SettingsProxy$registerContentObserverAsync$7, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass7 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $notifyForDescendants;
        final /* synthetic */ ContentObserver $settingsObserver;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(Uri uri, boolean z, ContentObserver contentObserver, Continuation continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$notifyForDescendants = z;
            this.$settingsObserver = contentObserver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SettingsProxy.this.new AnonymousClass7(this.$uri, this.$notifyForDescendants, this.$settingsObserver, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SettingsProxy.this.registerContentObserverSync(this.$uri, this.$notifyForDescendants, this.$settingsObserver);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.SettingsProxy$registerContentObserverAsync$8, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass8 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $notifyForDescendants;
        final /* synthetic */ Runnable $registered;
        final /* synthetic */ ContentObserver $settingsObserver;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(Uri uri, boolean z, ContentObserver contentObserver, Runnable runnable, Continuation continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$notifyForDescendants = z;
            this.$settingsObserver = contentObserver;
            this.$registered = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SettingsProxy.this.new AnonymousClass8(this.$uri, this.$notifyForDescendants, this.$settingsObserver, this.$registered, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SettingsProxy.this.registerContentObserverSync(this.$uri, this.$notifyForDescendants, this.$settingsObserver);
            this.$registered.run();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.SettingsProxy$unregisterContentObserverAsync$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    final class C17461 extends SuspendLambda implements Function2 {
        final /* synthetic */ ContentObserver $settingsObserver;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17461(ContentObserver contentObserver, Continuation continuation) {
            super(2, continuation);
            this.$settingsObserver = contentObserver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SettingsProxy.this.new C17461(this.$settingsObserver, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17461) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SettingsProxy settingsProxy = SettingsProxy.this;
                ContentObserver contentObserver = this.$settingsObserver;
                this.label = 1;
                if (settingsProxy.unregisterContentObserver(contentObserver, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static java.lang.Object executeOnSettingsScopeDispatcher$suspendImpl(com.android.systemui.util.settings.SettingsProxy r7, java.lang.String r8, kotlin.jvm.functions.Function0 r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.settings.SettingsProxy.executeOnSettingsScopeDispatcher$suspendImpl(com.android.systemui.util.settings.SettingsProxy, java.lang.String, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static float parseFloat(String str, float f) {
        return Companion.parseFloat(str, f);
    }

    static float parseFloatOrThrow(String str, String str2) {
        return Companion.parseFloatOrThrow(str, str2);
    }

    static long parseLongOrThrow(String str, String str2) {
        return Companion.parseLongOrThrow(str, str2);
    }

    static long parseLongOrUseDefault(String str, long j) {
        return Companion.parseLongOrUseDefault(str, j);
    }

    default Object executeOnSettingsScopeDispatcher(String str, Function0 function0, Continuation continuation) {
        return executeOnSettingsScopeDispatcher$suspendImpl(this, str, function0, continuation);
    }

    default boolean getBool(String str, boolean z) {
        return getInt(str, z ? 1 : 0) != 0;
    }

    ContentResolver getContentResolver();

    default float getFloat(String str, float f) {
        return Companion.parseFloat(getString(str), f);
    }

    default int getInt(String str) throws Settings.SettingNotFoundException {
        String string = getString(str);
        if (string == null) {
            throw new Settings.SettingNotFoundException(str);
        }
        try {
            return Integer.parseInt(string);
        } catch (NumberFormatException unused) {
            throw new Settings.SettingNotFoundException(str);
        }
    }

    default long getLong(String str, long j) {
        return Companion.parseLongOrUseDefault(getString(str), j);
    }

    CoroutineScope getSettingsScope();

    String getString(String str);

    Uri getUriFor(String str);

    default boolean putBool(String str, boolean z) {
        return putInt(str, z ? 1 : 0);
    }

    default boolean putFloat(String str, float f) {
        return putString(str, String.valueOf(f));
    }

    default boolean putInt(String str, int i) {
        return putString(str, String.valueOf(i));
    }

    default boolean putLong(String str, long j) {
        return putString(str, String.valueOf(j));
    }

    boolean putString(String str, String str2);

    boolean putString(String str, String str2, String str3, boolean z);

    default Object registerContentObserver(String str, boolean z, ContentObserver contentObserver, Continuation continuation) {
        SettingsProxy$$ExternalSyntheticLambda1 settingsProxy$$ExternalSyntheticLambda1 = new SettingsProxy$$ExternalSyntheticLambda1(0);
        settingsProxy$$ExternalSyntheticLambda1.f$0 = this;
        settingsProxy$$ExternalSyntheticLambda1.f$1 = str;
        settingsProxy$$ExternalSyntheticLambda1.f$2 = z;
        settingsProxy$$ExternalSyntheticLambda1.f$3 = contentObserver;
        VarHandle.storeStoreFence();
        Object objExecuteOnSettingsScopeDispatcher = executeOnSettingsScopeDispatcher("registerContentObserver-C", settingsProxy$$ExternalSyntheticLambda1, continuation);
        return objExecuteOnSettingsScopeDispatcher == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteOnSettingsScopeDispatcher : Unit.INSTANCE;
    }

    default Job registerContentObserverAsync(String str, boolean z, ContentObserver contentObserver, Runnable runnable) {
        return CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverAsync-F", null, null, new AnonymousClass6(str, z, contentObserver, runnable, null), 6);
    }

    default void registerContentObserverSync(Uri uri, boolean z, ContentObserver contentObserver) {
        String str;
        if (Trace.isTagEnabled(4096L)) {
            str = "SP#registerObserver#[" + uri + "]";
        } else {
            str = null;
        }
        boolean z2 = str != null;
        if (z2) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            getContentResolver().registerContentObserver(uri, z, contentObserver);
        } finally {
            if (z2) {
                Trace.traceEnd(4096L);
            }
        }
    }

    default Object unregisterContentObserver(ContentObserver contentObserver, Continuation continuation) {
        SettingsProxy$$ExternalSyntheticLambda0 settingsProxy$$ExternalSyntheticLambda0 = new SettingsProxy$$ExternalSyntheticLambda0();
        settingsProxy$$ExternalSyntheticLambda0.f$0 = this;
        settingsProxy$$ExternalSyntheticLambda0.f$1 = contentObserver;
        VarHandle.storeStoreFence();
        Object objExecuteOnSettingsScopeDispatcher = executeOnSettingsScopeDispatcher("unregisterContentObserver", settingsProxy$$ExternalSyntheticLambda0, continuation);
        return objExecuteOnSettingsScopeDispatcher == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteOnSettingsScopeDispatcher : Unit.INSTANCE;
    }

    default Job unregisterContentObserverAsync(ContentObserver contentObserver) {
        return CoroutineTracingKt.launchTraced$default(getSettingsScope(), "unregisterContentObserverAsync", null, null, new C17461(contentObserver, null), 6);
    }

    default void unregisterContentObserverSync(ContentObserver contentObserver) {
        String str = Trace.isTagEnabled(4096L) ? "SP#unregisterObserver" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            getContentResolver().unregisterContentObserver(contentObserver);
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    default boolean getBool(String str) {
        return getInt(str) != 0;
    }

    default float getFloat(String str) {
        return Companion.parseFloatOrThrow(str, getString(str));
    }

    default long getLong(String str) {
        return Companion.parseLongOrThrow(str, getString(str));
    }

    default int getInt(String str, int i) {
        String string = getString(str);
        if (string != null) {
            try {
                return Integer.parseInt(string);
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    default Job registerContentObserverAsync(String str, ContentObserver contentObserver, Runnable runnable) {
        return CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverAsync-B", null, null, new C17452(str, contentObserver, runnable, null), 6);
    }

    default Job registerContentObserverAsync(Uri uri, ContentObserver contentObserver) {
        return CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverAsync-C", null, null, new AnonymousClass3(uri, contentObserver, null), 6);
    }

    default Job registerContentObserverAsync(Uri uri, ContentObserver contentObserver, Runnable runnable) {
        return CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverAsync-D", null, null, new AnonymousClass4(uri, contentObserver, runnable, null), 6);
    }

    default Job registerContentObserverAsync(String str, boolean z, ContentObserver contentObserver) {
        return CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverAsync-E", null, null, new AnonymousClass5(str, z, contentObserver, null), 6);
    }

    default Job registerContentObserverAsync(String str, ContentObserver contentObserver) {
        return CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverAsync-A", null, null, new C17441(str, contentObserver, null), 6);
    }

    default Job registerContentObserverAsync(Uri uri, boolean z, ContentObserver contentObserver) {
        return CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverAsync-G", null, null, new AnonymousClass7(uri, z, contentObserver, null), 6);
    }

    default Job registerContentObserverAsync(Uri uri, boolean z, ContentObserver contentObserver, Runnable runnable) {
        return CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverAsync-H", null, null, new AnonymousClass8(uri, z, contentObserver, runnable, null), 6);
    }

    default Object registerContentObserver(Uri uri, ContentObserver contentObserver, Continuation continuation) {
        SettingsProxy$$ExternalSyntheticLambda2 settingsProxy$$ExternalSyntheticLambda2 = new SettingsProxy$$ExternalSyntheticLambda2(1);
        settingsProxy$$ExternalSyntheticLambda2.f$0 = this;
        settingsProxy$$ExternalSyntheticLambda2.f$1 = uri;
        settingsProxy$$ExternalSyntheticLambda2.f$2 = contentObserver;
        VarHandle.storeStoreFence();
        Object objExecuteOnSettingsScopeDispatcher = executeOnSettingsScopeDispatcher("registerContentObserver-B", settingsProxy$$ExternalSyntheticLambda2, continuation);
        return objExecuteOnSettingsScopeDispatcher == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteOnSettingsScopeDispatcher : Unit.INSTANCE;
    }

    default Object registerContentObserver(String str, ContentObserver contentObserver, Continuation continuation) {
        SettingsProxy$$ExternalSyntheticLambda2 settingsProxy$$ExternalSyntheticLambda2 = new SettingsProxy$$ExternalSyntheticLambda2(0);
        settingsProxy$$ExternalSyntheticLambda2.f$0 = this;
        settingsProxy$$ExternalSyntheticLambda2.f$1 = str;
        settingsProxy$$ExternalSyntheticLambda2.f$2 = contentObserver;
        VarHandle.storeStoreFence();
        Object objExecuteOnSettingsScopeDispatcher = executeOnSettingsScopeDispatcher("registerContentObserver-A", settingsProxy$$ExternalSyntheticLambda2, continuation);
        return objExecuteOnSettingsScopeDispatcher == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteOnSettingsScopeDispatcher : Unit.INSTANCE;
    }

    default Object registerContentObserver(Uri uri, boolean z, ContentObserver contentObserver, Continuation continuation) {
        SettingsProxy$$ExternalSyntheticLambda1 settingsProxy$$ExternalSyntheticLambda1 = new SettingsProxy$$ExternalSyntheticLambda1(1);
        settingsProxy$$ExternalSyntheticLambda1.f$0 = this;
        settingsProxy$$ExternalSyntheticLambda1.f$1 = uri;
        settingsProxy$$ExternalSyntheticLambda1.f$2 = z;
        settingsProxy$$ExternalSyntheticLambda1.f$3 = contentObserver;
        VarHandle.storeStoreFence();
        Object objExecuteOnSettingsScopeDispatcher = executeOnSettingsScopeDispatcher("registerContentObserver-D", settingsProxy$$ExternalSyntheticLambda1, continuation);
        return objExecuteOnSettingsScopeDispatcher == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteOnSettingsScopeDispatcher : Unit.INSTANCE;
    }

    default void registerContentObserverSync(Uri uri, ContentObserver contentObserver) {
        registerContentObserverSync(uri, false, contentObserver);
    }

    default void registerContentObserverSync(String str, boolean z, ContentObserver contentObserver) {
        registerContentObserverSync(getUriFor(str), z, contentObserver);
    }

    default void registerContentObserverSync(String str, ContentObserver contentObserver) {
        registerContentObserverSync(getUriFor(str), contentObserver);
    }
}
