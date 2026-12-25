package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.AsyncTypefaceCache;
import androidx.compose.ui.text.font.FontLoadingStrategy;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class FontListFontFamilyTypefaceAdapterKt {
    public static final Pair access$firstImmediatelyAvailable(List list, TypefaceRequest typefaceRequest, AsyncTypefaceCache asyncTypefaceCache, PlatformFontLoader platformFontLoader, Function1 function1) {
        Object objInvoke;
        Object objInvoke2;
        Object objM10817constructorimpl;
        Object objM4257unboximpl;
        int size = list.size();
        List listMutableListOf = null;
        for (int i = 0; i < size; i++) {
            Font font = (Font) list.get(i);
            int iMo4252getLoadingStrategyPKNRLFQ = font.mo4252getLoadingStrategyPKNRLFQ();
            FontLoadingStrategy.Companion companion = FontLoadingStrategy.Companion;
            if (iMo4252getLoadingStrategyPKNRLFQ == companion.m4269getBlockingPKNRLFQ()) {
                synchronized (asyncTypefaceCache.cacheLock) {
                    try {
                        AsyncTypefaceCache.Key key = new AsyncTypefaceCache.Key(font, platformFontLoader.getCacheKey());
                        AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResult = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.resultCache.get(key);
                        if (asyncTypefaceResult == null) {
                            asyncTypefaceResult = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.permanentCache.get(key);
                        }
                        if (asyncTypefaceResult != null) {
                            objInvoke2 = asyncTypefaceResult.m4257unboximpl();
                        } else {
                            try {
                                objInvoke = platformFontLoader.loadBlocking(font);
                            } catch (Exception unused) {
                                objInvoke = function1.invoke(typefaceRequest);
                            }
                            asyncTypefaceCache.put(font, platformFontLoader, objInvoke, false);
                            objInvoke2 = objInvoke;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (objInvoke2 == null) {
                    objInvoke2 = function1.invoke(typefaceRequest);
                }
                return TuplesKt.to(listMutableListOf, FontSynthesis_androidKt.m4286synthesizeTypefaceFxwP2eA(typefaceRequest.m4297getFontSynthesisGVVA2EU(), objInvoke2, font, typefaceRequest.getFontWeight(), typefaceRequest.m4296getFontStyle_LCdwA()));
            }
            if (iMo4252getLoadingStrategyPKNRLFQ == companion.m4270getOptionalLocalPKNRLFQ()) {
                synchronized (asyncTypefaceCache.cacheLock) {
                    try {
                        AsyncTypefaceCache.Key key2 = new AsyncTypefaceCache.Key(font, platformFontLoader.getCacheKey());
                        AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResult2 = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.resultCache.get(key2);
                        if (asyncTypefaceResult2 == null) {
                            asyncTypefaceResult2 = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.permanentCache.get(key2);
                        }
                        if (asyncTypefaceResult2 != null) {
                            objM4257unboximpl = asyncTypefaceResult2.m4257unboximpl();
                        } else {
                            try {
                                objM10817constructorimpl = Result.m10817constructorimpl(platformFontLoader.loadBlocking(font));
                            } catch (Throwable th2) {
                                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th2));
                            }
                            objM4257unboximpl = objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl;
                            asyncTypefaceCache.put(font, platformFontLoader, objM4257unboximpl, false);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                if (objM4257unboximpl != null) {
                    return TuplesKt.to(listMutableListOf, FontSynthesis_androidKt.m4286synthesizeTypefaceFxwP2eA(typefaceRequest.m4297getFontSynthesisGVVA2EU(), objM4257unboximpl, font, typefaceRequest.getFontWeight(), typefaceRequest.m4296getFontStyle_LCdwA()));
                }
            } else {
                if (iMo4252getLoadingStrategyPKNRLFQ != companion.m4268getAsyncPKNRLFQ()) {
                    Gson$$ExternalSyntheticBUOutline0.m$1(font, "Unknown font type ");
                    return null;
                }
                AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResultM4255get1ASDuI8 = asyncTypefaceCache.m4255get1ASDuI8(font, platformFontLoader);
                if (asyncTypefaceResultM4255get1ASDuI8 != null) {
                    if (asyncTypefaceResultM4255get1ASDuI8.m4257unboximpl() != null && asyncTypefaceResultM4255get1ASDuI8.m4257unboximpl() != null) {
                        return TuplesKt.to(listMutableListOf, FontSynthesis_androidKt.m4286synthesizeTypefaceFxwP2eA(typefaceRequest.m4297getFontSynthesisGVVA2EU(), asyncTypefaceResultM4255get1ASDuI8.m4257unboximpl(), font, typefaceRequest.getFontWeight(), typefaceRequest.m4296getFontStyle_LCdwA()));
                    }
                } else if (listMutableListOf == null) {
                    listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(font);
                } else {
                    listMutableListOf.add(font);
                }
            }
        }
        return TuplesKt.to(listMutableListOf, function1.invoke(typefaceRequest));
    }
}
