package androidx.compose.ui.text.font;

import androidx.collection.LruCache;
import androidx.compose.runtime.State;
import androidx.compose.ui.text.font.TypefaceResult;
import androidx.compose.ui.text.platform.SynchronizedObject;
import com.oplus.tingle.ipc.SlaveBinder$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TypefaceRequestCache {
    private final SynchronizedObject lock = new SynchronizedObject();
    private final LruCache resultCache = new LruCache(16);

    /* renamed from: $r8$lambda$yoAm4_omYXKQFjh8_hOm5ZBGY-I, reason: not valid java name */
    public static Unit m4298$r8$lambda$yoAm4_omYXKQFjh8_hOm5ZBGYI(TypefaceRequestCache typefaceRequestCache, TypefaceRequest typefaceRequest, TypefaceResult typefaceResult) {
        synchronized (typefaceRequestCache.lock) {
            try {
                boolean cacheable = typefaceResult.getCacheable();
                LruCache lruCache = typefaceRequestCache.resultCache;
                if (cacheable) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Unit.INSTANCE;
    }

    public final TypefaceResult get$ui_text(TypefaceRequest typefaceRequest) {
        TypefaceResult typefaceResult;
        synchronized (this.lock) {
            typefaceResult = (TypefaceResult) this.resultCache.get(typefaceRequest);
        }
        return typefaceResult;
    }

    public final SynchronizedObject getLock$ui_text() {
        return this.lock;
    }

    public final int getSize$ui_text() {
        int size;
        synchronized (this.lock) {
            size = this.resultCache.size();
        }
        return size;
    }

    public final void preWarmCache(List<TypefaceRequest> list, Function1 function1) {
        TypefaceResult typefaceResult;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            TypefaceRequest typefaceRequest = list.get(i);
            synchronized (this.lock) {
                typefaceResult = (TypefaceResult) this.resultCache.get(typefaceRequest);
            }
            if (typefaceResult == null) {
                try {
                    TypefaceResult typefaceResult2 = (TypefaceResult) function1.invoke(typefaceRequest);
                    if (typefaceResult2 instanceof TypefaceResult.Async) {
                        continue;
                    }
                } catch (Exception e) {
                    SlaveBinder$$ExternalSyntheticBUOutline0.m("Could not load font", e);
                    return;
                }
            }
        }
    }

    public final State runCached(TypefaceRequest typefaceRequest, Function1 function1) {
        synchronized (this.lock) {
            TypefaceResult typefaceResult = (TypefaceResult) this.resultCache.get(typefaceRequest);
            if (typefaceResult != null) {
                if (typefaceResult.getCacheable()) {
                    return typefaceResult;
                }
            }
            try {
                TypefaceRequestCache$$ExternalSyntheticLambda0 typefaceRequestCache$$ExternalSyntheticLambda0 = new TypefaceRequestCache$$ExternalSyntheticLambda0();
                typefaceRequestCache$$ExternalSyntheticLambda0.f$0 = this;
                typefaceRequestCache$$ExternalSyntheticLambda0.f$1 = typefaceRequest;
                VarHandle.storeStoreFence();
                TypefaceResult typefaceResult2 = (TypefaceResult) function1.invoke(typefaceRequestCache$$ExternalSyntheticLambda0);
                synchronized (this.lock) {
                    if (this.resultCache.get(typefaceRequest) == null && typefaceResult2.getCacheable()) {
                        this.resultCache.put(typefaceRequest, typefaceResult2);
                    }
                }
                return typefaceResult2;
            } catch (Exception e) {
                SlaveBinder$$ExternalSyntheticBUOutline0.m("Could not load font", e);
                return null;
            }
        }
    }
}
