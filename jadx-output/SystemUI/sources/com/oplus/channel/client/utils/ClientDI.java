package com.oplus.channel.client.utils;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ClientDI {
    public static final ClientDI INSTANCE = new ClientDI();
    private static final ConcurrentHashMap<KClass, Lazy> singleInstanceMap = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<KClass, Function1> factoryInstanceMap = new ConcurrentHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.channel.client.utils.ClientDI$injectSingle$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Lazy {
        @Override // kotlin.Lazy
        public Object getValue() {
            return null;
        }

        @Override // kotlin.Lazy
        public boolean isInitialized() {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.channel.client.utils.ClientDI$single$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class C19421 extends Lambda implements Function0 {
        final /* synthetic */ Function0 $provider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19421(Function0 function0) {
            super(0);
            this.$provider = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.$provider.invoke();
        }
    }

    private ClientDI() {
    }

    public final void destroy() {
        factoryInstanceMap.clear();
        singleInstanceMap.clear();
    }

    public final <T> void factory(Function1 function1) {
        getFactoryInstanceMap();
        Intrinsics.throwUndefinedForReified();
        throw null;
    }

    public final ConcurrentHashMap<KClass, Function1> getFactoryInstanceMap() {
        return factoryInstanceMap;
    }

    public final ConcurrentHashMap<KClass, Lazy> getSingleInstanceMap() {
        return singleInstanceMap;
    }

    public final <T> T injectFactory(Object... objArr) {
        getFactoryInstanceMap();
        Intrinsics.throwUndefinedForReified();
        throw null;
    }

    public final <T> Lazy injectSingle() {
        getSingleInstanceMap();
        Intrinsics.throwUndefinedForReified();
        throw null;
    }

    public final void onError(String str) {
        if (UtilsKt.isAppDebugChannelClient()) {
            Path$$ExternalSyntheticBUOutline0.m$1(str);
        } else {
            LogUtil.e("ClientDI", Intrinsics.stringPlus(str, "onError, "));
        }
    }

    public final <T> T params(List<? extends Object> list, int i) {
        list.get(i);
        Intrinsics.throwUndefinedForReified();
        throw null;
    }

    public final <T> void single(Function0 function0) {
        getSingleInstanceMap();
        Intrinsics.throwUndefinedForReified();
        throw null;
    }

    public final <T> void unLoadFactory() {
        getFactoryInstanceMap();
        Intrinsics.throwUndefinedForReified();
        throw null;
    }

    public final <T> void unLoadSingle() {
        getSingleInstanceMap();
        Intrinsics.throwUndefinedForReified();
        throw null;
    }
}
