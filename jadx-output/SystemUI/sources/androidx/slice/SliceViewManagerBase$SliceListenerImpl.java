package androidx.slice;

import android.content.Context;
import android.net.Uri;
import androidx.collection.ArraySet;
import androidx.slice.Slice;
import androidx.slice.widget.SliceLiveData;
import androidx.slice.widget.SliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliceViewManagerBase$SliceListenerImpl {
    public SliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0 mCallback;
    public SliceViewManagerBase$1 mExecutor;
    public AnonymousClass2 mObserver;
    public boolean mPinned;
    public AnonymousClass1 mUpdateSlice;
    public Uri mUri;
    public /* synthetic */ SliceViewManagerWrapper this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.slice.SliceViewManagerBase$SliceListenerImpl$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ SliceViewManagerBase$SliceListenerImpl this$1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.slice.SliceViewManagerBase$SliceListenerImpl$1$1, reason: invalid class name and collision with other inner class name */
        public final class RunnableC00511 implements Runnable {
            public /* synthetic */ AnonymousClass1 this$2;
            public /* synthetic */ Slice val$s;

            @Override // java.lang.Runnable
            public final void run() {
                SliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0 sliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0 = this.this$2.this$1.mCallback;
                sliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0.f$0.postValue(this.val$s);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            SliceViewManagerBase$SliceListenerImpl sliceViewManagerBase$SliceListenerImpl = this.this$1;
            if (!sliceViewManagerBase$SliceListenerImpl.mPinned) {
                try {
                    sliceViewManagerBase$SliceListenerImpl.this$0.pinSlice(sliceViewManagerBase$SliceListenerImpl.mUri);
                    sliceViewManagerBase$SliceListenerImpl.mPinned = true;
                } catch (SecurityException unused) {
                }
            }
            SliceViewManagerBase$SliceListenerImpl sliceViewManagerBase$SliceListenerImpl2 = this.this$1;
            Context context = sliceViewManagerBase$SliceListenerImpl2.this$0.mContext;
            Uri uri = sliceViewManagerBase$SliceListenerImpl2.mUri;
            ArraySet<SliceSpec> arraySet = SliceLiveData.SUPPORTED_SPECS;
            android.app.slice.SliceManager sliceManager = (android.app.slice.SliceManager) Slice.Api23Impl.getSystemService(context, android.app.slice.SliceManager.class);
            ArraySet arraySet2 = new ArraySet(0);
            if (arraySet != null) {
                for (SliceSpec sliceSpec : arraySet) {
                    arraySet2.add(sliceSpec == null ? null : new android.app.slice.SliceSpec(sliceSpec.getType(), sliceSpec.getRevision()));
                }
            }
            Slice sliceWrap = SliceConvert.wrap(Slice.Api28Impl.bindSlice(sliceManager, uri, arraySet2), context);
            SliceViewManagerBase$1 sliceViewManagerBase$1 = this.this$1.mExecutor;
            RunnableC00511 runnableC00511 = new RunnableC00511();
            runnableC00511.this$2 = this;
            runnableC00511.val$s = sliceWrap;
            VarHandle.storeStoreFence();
            sliceViewManagerBase$1.execute(runnableC00511);
        }
    }

    public final void stopListening() {
        SliceViewManagerWrapper sliceViewManagerWrapper = this.this$0;
        sliceViewManagerWrapper.mContext.getContentResolver().unregisterContentObserver(this.mObserver);
        if (this.mPinned) {
            try {
                sliceViewManagerWrapper.mManager.unpinSlice(this.mUri);
            } catch (IllegalStateException unused) {
            }
            this.mPinned = false;
        }
    }
}
