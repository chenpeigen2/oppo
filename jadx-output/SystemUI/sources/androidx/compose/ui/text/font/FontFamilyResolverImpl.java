package androidx.compose.ui.text.font;

import androidx.compose.runtime.State;
import androidx.compose.ui.text.font.FontFamily;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FontFamilyResolverImpl implements FontFamily.Resolver {
    private final Function1 createDefaultTypeface;
    private final FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter;
    private final PlatformFontFamilyTypefaceAdapter platformFamilyTypefaceAdapter;
    private final PlatformFontLoader platformFontLoader;
    private final PlatformResolveInterceptor platformResolveInterceptor;
    private final TypefaceRequestCache typefaceRequestCache;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.ui.text.font.FontFamilyResolverImpl$preload$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FontFamilyResolverImpl.this.preload(null, this);
        }
    }

    public static TypefaceResult $r8$lambda$Qeb1b_Sm9krOS8DzOqWH4OENd3I(FontFamilyResolverImpl fontFamilyResolverImpl, TypefaceRequest typefaceRequest) {
        final int i = 0;
        TypefaceResult typefaceResultResolve = fontFamilyResolverImpl.fontListFontFamilyTypefaceAdapter.resolve(typefaceRequest, fontFamilyResolverImpl.platformFontLoader, new Function1() { // from class: androidx.compose.ui.text.font.FontFamilyResolverImpl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i) {
                }
                return Unit.INSTANCE;
            }
        }, fontFamilyResolverImpl.createDefaultTypeface);
        if (typefaceResultResolve != null) {
            return typefaceResultResolve;
        }
        final int i2 = 1;
        TypefaceResult typefaceResultResolve2 = fontFamilyResolverImpl.platformFamilyTypefaceAdapter.resolve(typefaceRequest, fontFamilyResolverImpl.platformFontLoader, new Function1() { // from class: androidx.compose.ui.text.font.FontFamilyResolverImpl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i2) {
                }
                return Unit.INSTANCE;
            }
        }, fontFamilyResolverImpl.createDefaultTypeface);
        if (typefaceResultResolve2 != null) {
            return typefaceResultResolve2;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Could not load font");
        return null;
    }

    /* renamed from: $r8$lambda$YHXaXOSqDri-YitZELtPU6VY2U0, reason: not valid java name */
    public static TypefaceResult m4263$r8$lambda$YHXaXOSqDriYitZELtPU6VY2U0(FontFamilyResolverImpl fontFamilyResolverImpl, TypefaceRequest typefaceRequest, Function1 function1) {
        TypefaceResult typefaceResultResolve = fontFamilyResolverImpl.fontListFontFamilyTypefaceAdapter.resolve(typefaceRequest, fontFamilyResolverImpl.platformFontLoader, function1, fontFamilyResolverImpl.createDefaultTypeface);
        if (typefaceResultResolve != null) {
            return typefaceResultResolve;
        }
        TypefaceResult typefaceResultResolve2 = fontFamilyResolverImpl.platformFamilyTypefaceAdapter.resolve(typefaceRequest, fontFamilyResolverImpl.platformFontLoader, function1, fontFamilyResolverImpl.createDefaultTypeface);
        if (typefaceResultResolve2 != null) {
            return typefaceResultResolve2;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Could not load font");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.compose.ui.text.font.PlatformResolveInterceptor] */
    public /* synthetic */ FontFamilyResolverImpl(PlatformFontLoader platformFontLoader, AndroidFontResolveInterceptor androidFontResolveInterceptor, TypefaceRequestCache typefaceRequestCache, FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter, int i) {
        this(platformFontLoader, (i & 2) != 0 ? PlatformResolveInterceptor.Companion.getDefault$ui_text() : androidFontResolveInterceptor, (i & 4) != 0 ? FontFamilyResolverKt.getGlobalTypefaceRequestCache() : typefaceRequestCache, (i & 8) != 0 ? new FontListFontFamilyTypefaceAdapter(FontFamilyResolverKt.getGlobalAsyncTypefaceCache()) : fontListFontFamilyTypefaceAdapter, new PlatformFontFamilyTypefaceAdapter());
    }

    public final PlatformFontLoader getPlatformFontLoader$ui_text() {
        return this.platformFontLoader;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.ui.text.font.FontFamily.Resolver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object preload(androidx.compose.ui.text.font.FontFamily r12, kotlin.coroutines.Continuation r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof androidx.compose.ui.text.font.FontFamilyResolverImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r13
            androidx.compose.ui.text.font.FontFamilyResolverImpl$preload$1 r0 = (androidx.compose.ui.text.font.FontFamilyResolverImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.ui.text.font.FontFamilyResolverImpl$preload$1 r0 = new androidx.compose.ui.text.font.FontFamilyResolverImpl$preload$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2d
            java.lang.Object r12 = r0.L$0
            androidx.compose.ui.text.font.FontFamily r12 = (androidx.compose.ui.text.font.FontFamily) r12
            kotlin.ResultKt.throwOnFailure(r13)
            goto L4d
        L2d:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            r11 = 0
            return r11
        L34:
            kotlin.ResultKt.throwOnFailure(r13)
            boolean r13 = r12 instanceof androidx.compose.ui.text.font.FontListFontFamily
            if (r13 != 0) goto L3e
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L3e:
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter r13 = r11.fontListFontFamilyTypefaceAdapter
            androidx.compose.ui.text.font.PlatformFontLoader r2 = r11.platformFontLoader
            r0.L$0 = r12
            r0.label = r3
            java.lang.Object r13 = r13.preload(r12, r2, r0)
            if (r13 != r1) goto L4d
            return r1
        L4d:
            r13 = r12
            androidx.compose.ui.text.font.FontListFontFamily r13 = (androidx.compose.ui.text.font.FontListFontFamily) r13
            java.util.List r13 = r13.getFonts()
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r13.size()
            r0.<init>(r1)
            r1 = r13
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r2 = 0
        L65:
            if (r2 >= r1) goto L9e
            java.lang.Object r4 = r13.get(r2)
            androidx.compose.ui.text.font.Font r4 = (androidx.compose.ui.text.font.Font) r4
            androidx.compose.ui.text.font.TypefaceRequest r5 = new androidx.compose.ui.text.font.TypefaceRequest
            androidx.compose.ui.text.font.PlatformResolveInterceptor r6 = r11.platformResolveInterceptor
            androidx.compose.ui.text.font.FontFamily r6 = r6.interceptFontFamily(r12)
            androidx.compose.ui.text.font.PlatformResolveInterceptor r7 = r11.platformResolveInterceptor
            androidx.compose.ui.text.font.FontWeight r8 = r4.getWeight()
            androidx.compose.ui.text.font.FontWeight r7 = r7.interceptFontWeight(r8)
            androidx.compose.ui.text.font.PlatformResolveInterceptor r8 = r11.platformResolveInterceptor
            int r4 = r4.mo4253getStyle_LCdwA()
            r8.getClass()
            androidx.compose.ui.text.font.FontSynthesis$Companion r8 = androidx.compose.ui.text.font.FontSynthesis.Companion
            int r9 = r8.m4282getAllGVVA2EU()
            androidx.compose.ui.text.font.PlatformFontLoader r8 = r11.platformFontLoader
            java.lang.Object r10 = r8.getCacheKey()
            r8 = r4
            r5.<init>(r6, r7, r8, r9, r10)
            r0.add(r5)
            int r2 = r2 + 1
            goto L65
        L9e:
            androidx.compose.ui.text.font.TypefaceRequestCache r12 = r11.typefaceRequestCache
            androidx.compose.ui.text.font.FontFamilyResolverImpl$$ExternalSyntheticLambda0 r13 = new androidx.compose.ui.text.font.FontFamilyResolverImpl$$ExternalSyntheticLambda0
            r13.<init>(r3)
            r13.f$0 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r12.preWarmCache(r0, r13)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.font.FontFamilyResolverImpl.preload(androidx.compose.ui.text.font.FontFamily, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final State resolve(TypefaceRequest typefaceRequest) {
        TypefaceRequestCache typefaceRequestCache = this.typefaceRequestCache;
        FontFamilyResolverImpl$$ExternalSyntheticLambda2 fontFamilyResolverImpl$$ExternalSyntheticLambda2 = new FontFamilyResolverImpl$$ExternalSyntheticLambda2();
        fontFamilyResolverImpl$$ExternalSyntheticLambda2.f$0 = this;
        fontFamilyResolverImpl$$ExternalSyntheticLambda2.f$1 = typefaceRequest;
        VarHandle.storeStoreFence();
        return typefaceRequestCache.runCached(typefaceRequest, fontFamilyResolverImpl$$ExternalSyntheticLambda2);
    }

    @Override // androidx.compose.ui.text.font.FontFamily.Resolver
    /* renamed from: resolve-DPcqOEQ */
    public State mo4262resolveDPcqOEQ(FontFamily fontFamily, FontWeight fontWeight, int i, int i2) {
        FontFamily fontFamilyInterceptFontFamily = this.platformResolveInterceptor.interceptFontFamily(fontFamily);
        FontWeight fontWeightInterceptFontWeight = this.platformResolveInterceptor.interceptFontWeight(fontWeight);
        this.platformResolveInterceptor.getClass();
        this.platformResolveInterceptor.getClass();
        return resolve(new TypefaceRequest(fontFamilyInterceptFontFamily, fontWeightInterceptFontWeight, i, i2, this.platformFontLoader.getCacheKey()));
    }

    public FontFamilyResolverImpl(PlatformFontLoader platformFontLoader, PlatformResolveInterceptor platformResolveInterceptor, TypefaceRequestCache typefaceRequestCache, FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter, PlatformFontFamilyTypefaceAdapter platformFontFamilyTypefaceAdapter) {
        this.platformFontLoader = platformFontLoader;
        this.platformResolveInterceptor = platformResolveInterceptor;
        this.typefaceRequestCache = typefaceRequestCache;
        this.fontListFontFamilyTypefaceAdapter = fontListFontFamilyTypefaceAdapter;
        this.platformFamilyTypefaceAdapter = platformFontFamilyTypefaceAdapter;
        FontFamilyResolverImpl$$ExternalSyntheticLambda0 fontFamilyResolverImpl$$ExternalSyntheticLambda0 = new FontFamilyResolverImpl$$ExternalSyntheticLambda0(0);
        fontFamilyResolverImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.createDefaultTypeface = fontFamilyResolverImpl$$ExternalSyntheticLambda0;
    }
}
