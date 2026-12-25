package androidx.core.provider;

import android.graphics.Typeface;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.provider.FontRequestWorker;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CallbackWrapper {
    public TypefaceCompat.ResourcesCallbackAdapter mCallback;
    public RequestExecutor$HandlerExecutor mExecutor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.core.provider.CallbackWrapper$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ TypefaceCompat.ResourcesCallbackAdapter val$callback;
        public /* synthetic */ Typeface val$typeface;

        @Override // java.lang.Runnable
        public final void run() {
            TypefaceCompat.ResourcesCallbackAdapter resourcesCallbackAdapter = this.val$callback;
            Typeface typeface = this.val$typeface;
            ResourcesCompat.FontCallback fontCallback = resourcesCallbackAdapter.mFontCallback;
            if (fontCallback != null) {
                fontCallback.onFontRetrieved(typeface);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.core.provider.CallbackWrapper$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ TypefaceCompat.ResourcesCallbackAdapter val$callback;
        public /* synthetic */ int val$reason;

        @Override // java.lang.Runnable
        public final void run() {
            TypefaceCompat.ResourcesCallbackAdapter resourcesCallbackAdapter = this.val$callback;
            int i = this.val$reason;
            ResourcesCompat.FontCallback fontCallback = resourcesCallbackAdapter.mFontCallback;
            if (fontCallback != null) {
                fontCallback.onFontRetrievalFailed(i);
            }
        }
    }

    public final void onTypefaceResult(FontRequestWorker.TypefaceResult typefaceResult) {
        RequestExecutor$HandlerExecutor requestExecutor$HandlerExecutor = this.mExecutor;
        TypefaceCompat.ResourcesCallbackAdapter resourcesCallbackAdapter = this.mCallback;
        int i = typefaceResult.mResult;
        if (i != 0) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.val$callback = resourcesCallbackAdapter;
            anonymousClass2.val$reason = i;
            VarHandle.storeStoreFence();
            requestExecutor$HandlerExecutor.execute(anonymousClass2);
            return;
        }
        Typeface typeface = typefaceResult.mTypeface;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.val$callback = resourcesCallbackAdapter;
        anonymousClass1.val$typeface = typeface;
        VarHandle.storeStoreFence();
        requestExecutor$HandlerExecutor.execute(anonymousClass1);
    }
}
