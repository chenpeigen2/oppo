package androidx.compose.ui.text.font;

import android.content.Context;
import androidx.compose.ui.text.font.FontLoadingStrategy;
import androidx.core.content.res.ResourcesCompat;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AndroidFontLoader implements PlatformFontLoader {
    private final Object cacheKey;
    public final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.ui.text.font.AndroidFontLoader$awaitLoad$1, reason: invalid class name */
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
            return AndroidFontLoader.this.awaitLoad(null, this);
        }
    }

    public AndroidFontLoader(Context context) {
        this.context = context.getApplicationContext();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a5, code lost:
    
        if (r15 == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object awaitLoad(androidx.compose.ui.text.font.Font r14, kotlin.coroutines.Continuation r15) throws android.content.res.Resources.NotFoundException {
        /*
            r13 = this;
            boolean r0 = r15 instanceof androidx.compose.ui.text.font.AndroidFontLoader.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r15
            androidx.compose.ui.text.font.AndroidFontLoader$awaitLoad$1 r0 = (androidx.compose.ui.text.font.AndroidFontLoader.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.ui.text.font.AndroidFontLoader$awaitLoad$1 r0 = new androidx.compose.ui.text.font.AndroidFontLoader$awaitLoad$1
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3c
            if (r2 == r5) goto L38
            if (r2 != r4) goto L32
            java.lang.Object r14 = r0.L$0
            androidx.compose.ui.text.font.Font r14 = (androidx.compose.ui.text.font.Font) r14
            kotlin.ResultKt.throwOnFailure(r15)
            goto La8
        L32:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r13)
            return r3
        L38:
            kotlin.ResultKt.throwOnFailure(r15)
            return r15
        L3c:
            kotlin.ResultKt.throwOnFailure(r15)
            boolean r15 = r14 instanceof androidx.compose.ui.text.font.AndroidFont
            if (r15 == 0) goto L57
            androidx.compose.ui.text.font.AndroidFont r14 = (androidx.compose.ui.text.font.AndroidFont) r14
            androidx.compose.ui.text.font.AndroidFont$TypefaceLoader r15 = r14.getTypefaceLoader()
            android.content.Context r13 = r13.context
            r0.label = r5
            androidx.compose.ui.text.font.NamedFontLoader r15 = (androidx.compose.ui.text.font.NamedFontLoader) r15
            java.lang.Object r13 = r15.awaitLoad(r13, r14, r0)
            if (r13 != r1) goto L56
            goto La7
        L56:
            return r13
        L57:
            boolean r15 = r14 instanceof androidx.compose.ui.text.font.ResourceFont
            if (r15 == 0) goto Lb7
            r15 = r14
            androidx.compose.ui.text.font.ResourceFont r15 = (androidx.compose.ui.text.font.ResourceFont) r15
            android.content.Context r6 = r13.context
            r0.L$0 = r14
            r0.label = r4
            kotlinx.coroutines.CancellableContinuationImpl r2 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r0)
            r2.<init>(r3, r5)
            r2.initCancellability()
            int r7 = r15.getResId()
            androidx.compose.ui.text.font.AndroidFontLoader_androidKt$loadAsync$2$1 r10 = new androidx.compose.ui.text.font.AndroidFontLoader_androidKt$loadAsync$2$1
            r10.<init>()
            r10.$continuation = r2
            r10.$this_loadAsync = r15
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.ThreadLocal r15 = androidx.core.content.res.ResourcesCompat.sTempTypedValue
            boolean r15 = r6.isRestricted()
            if (r15 == 0) goto L8d
            r15 = -4
            r10.callbackFailAsync(r15)
            goto L98
        L8d:
            android.util.TypedValue r8 = new android.util.TypedValue
            r8.<init>()
            r11 = 0
            r12 = 0
            r9 = 0
            androidx.core.content.res.ResourcesCompat.loadFont(r6, r7, r8, r9, r10, r11, r12)
        L98:
            java.lang.Object r15 = r2.getResult()
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r15 != r2) goto La5
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
        La5:
            if (r15 != r1) goto La8
        La7:
            return r1
        La8:
            android.graphics.Typeface r15 = (android.graphics.Typeface) r15
            androidx.compose.ui.text.font.ResourceFont r14 = (androidx.compose.ui.text.font.ResourceFont) r14
            androidx.compose.ui.text.font.FontVariation$Settings r14 = r14.getVariationSettings()
            android.content.Context r13 = r13.context
            android.graphics.Typeface r13 = androidx.compose.ui.text.font.PlatformTypefaces_androidKt.setFontVariationSettings(r15, r14, r13)
            return r13
        Lb7:
            java.lang.String r13 = "Unknown font type: "
            com.google.gson.Gson$$ExternalSyntheticBUOutline0.m(r14, r13)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.font.AndroidFontLoader.awaitLoad(androidx.compose.ui.text.font.Font, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    public Object getCacheKey() {
        return this.cacheKey;
    }

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    public android.graphics.Typeface loadBlocking(Font font) {
        Object objM10817constructorimpl;
        android.graphics.Typeface font2;
        if (font instanceof AndroidFont) {
            AndroidFont androidFont = (AndroidFont) font;
            return ((NamedFontLoader) androidFont.getTypefaceLoader()).loadBlocking(this.context, androidFont);
        }
        if (font instanceof ResourceFont) {
            ResourceFont resourceFont = (ResourceFont) font;
            int iMo4252getLoadingStrategyPKNRLFQ = resourceFont.mo4252getLoadingStrategyPKNRLFQ();
            FontLoadingStrategy.Companion companion = FontLoadingStrategy.Companion;
            if (iMo4252getLoadingStrategyPKNRLFQ == companion.m4269getBlockingPKNRLFQ()) {
                font2 = ResourcesCompat.getFont(resourceFont.getResId(), this.context);
                font2.getClass();
            } else if (iMo4252getLoadingStrategyPKNRLFQ == companion.m4270getOptionalLocalPKNRLFQ()) {
                try {
                    android.graphics.Typeface font3 = ResourcesCompat.getFont(((ResourceFont) font).getResId(), this.context);
                    font3.getClass();
                    objM10817constructorimpl = Result.m10817constructorimpl(font3);
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                font2 = (android.graphics.Typeface) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
            } else {
                if (iMo4252getLoadingStrategyPKNRLFQ == companion.m4268getAsyncPKNRLFQ()) {
                    Expressions$28$$ExternalSyntheticBUOutline0.m("Unsupported Async font load path");
                    return null;
                }
                Regex$$ExternalSyntheticBUOutline0.m(FontLoadingStrategy.m4267toStringimpl(resourceFont.mo4252getLoadingStrategyPKNRLFQ()), "Unknown loading type ");
            }
            return PlatformTypefaces_androidKt.setFontVariationSettings(font2, resourceFont.getVariationSettings(), this.context);
        }
        return null;
    }
}
