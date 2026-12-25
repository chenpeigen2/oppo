package androidx.slice.widget;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import android.util.Pair;
import androidx.collection.ArraySet;
import androidx.lifecycle.LiveData;
import androidx.slice.Slice;
import androidx.slice.SliceConvert;
import androidx.slice.SliceSpec;
import androidx.slice.SliceSpecs;
import androidx.slice.SliceViewManagerBase$SliceListenerImpl;
import androidx.slice.SliceViewManagerWrapper;
import com.android.systemui.volume.VolumePanelDialogDelegate;
import com.android.systemui.volume.VolumePanelDialogDelegate$$ExternalSyntheticLambda3;
import java.lang.invoke.VarHandle;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SliceLiveData {
    public static final ArraySet SUPPORTED_SPECS;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SliceLiveDataImpl extends LiveData {
        public final VolumePanelDialogDelegate$$ExternalSyntheticLambda3 mListener;
        public final SliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0 mSliceCallback;
        public final SliceViewManagerWrapper mSliceViewManager;
        public final AnonymousClass1 mUpdateSlice;
        public Uri mUri;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.slice.widget.SliceLiveData$SliceLiveDataImpl$1, reason: invalid class name */
        public final class AnonymousClass1 implements Runnable {
            public /* synthetic */ SliceLiveDataImpl this$0;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    SliceLiveDataImpl sliceLiveDataImpl = this.this$0;
                    Uri uri = sliceLiveDataImpl.mUri;
                    SliceViewManagerWrapper sliceViewManagerWrapper = sliceLiveDataImpl.mSliceViewManager;
                    if (uri == null) {
                        sliceViewManagerWrapper.getClass();
                        throw null;
                    }
                    sliceViewManagerWrapper.getClass();
                    Slice sliceWrap = sliceViewManagerWrapper.isAuthoritySuspended(uri.getAuthority()) ? null : SliceConvert.wrap(sliceViewManagerWrapper.mManager.bindSlice(uri, sliceViewManagerWrapper.mSpecs), sliceViewManagerWrapper.mContext);
                    SliceLiveDataImpl sliceLiveDataImpl2 = this.this$0;
                    if (sliceLiveDataImpl2.mUri == null && sliceWrap != null) {
                        sliceLiveDataImpl2.mUri = sliceWrap.getUri();
                        SliceLiveDataImpl sliceLiveDataImpl3 = this.this$0;
                        sliceLiveDataImpl3.mSliceViewManager.registerSliceCallback(sliceLiveDataImpl3.mUri, sliceLiveDataImpl3.mSliceCallback);
                    }
                    this.this$0.postValue(sliceWrap);
                } catch (IllegalArgumentException e) {
                    VolumePanelDialogDelegate$$ExternalSyntheticLambda3 volumePanelDialogDelegate$$ExternalSyntheticLambda3 = this.this$0.mListener;
                    if (volumePanelDialogDelegate$$ExternalSyntheticLambda3 != null) {
                        VolumePanelDialogDelegate volumePanelDialogDelegate = volumePanelDialogDelegate$$ExternalSyntheticLambda3.f$0;
                        Uri uri2 = volumePanelDialogDelegate$$ExternalSyntheticLambda3.f$1;
                        if (!volumePanelDialogDelegate.removeSliceLiveData(uri2)) {
                            volumePanelDialogDelegate.mLoadedSlices.add(uri2);
                        }
                    } else {
                        Log.e("SliceLiveData", "Error binding slice", e);
                    }
                    this.this$0.postValue(null);
                } catch (Exception e2) {
                    VolumePanelDialogDelegate$$ExternalSyntheticLambda3 volumePanelDialogDelegate$$ExternalSyntheticLambda32 = this.this$0.mListener;
                    if (volumePanelDialogDelegate$$ExternalSyntheticLambda32 != null) {
                        VolumePanelDialogDelegate volumePanelDialogDelegate2 = volumePanelDialogDelegate$$ExternalSyntheticLambda32.f$0;
                        Uri uri3 = volumePanelDialogDelegate$$ExternalSyntheticLambda32.f$1;
                        if (!volumePanelDialogDelegate2.removeSliceLiveData(uri3)) {
                            volumePanelDialogDelegate2.mLoadedSlices.add(uri3);
                        }
                    } else {
                        Log.e("SliceLiveData", "Error binding slice", e2);
                    }
                    this.this$0.postValue(null);
                }
            }
        }

        public SliceLiveDataImpl(Context context, Uri uri, VolumePanelDialogDelegate$$ExternalSyntheticLambda3 volumePanelDialogDelegate$$ExternalSyntheticLambda3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            this.mUpdateSlice = anonymousClass1;
            SliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0 sliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0 = new SliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0();
            sliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mSliceCallback = sliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0;
            this.mSliceViewManager = SliceViewManagerWrapper.getInstance(context);
            this.mUri = uri;
            this.mListener = volumePanelDialogDelegate$$ExternalSyntheticLambda3;
        }

        @Override // androidx.lifecycle.LiveData
        public final void onActive() {
            AsyncTask.execute(this.mUpdateSlice);
            Uri uri = this.mUri;
            if (uri != null) {
                this.mSliceViewManager.registerSliceCallback(uri, this.mSliceCallback);
            }
        }

        @Override // androidx.lifecycle.LiveData
        public final void onInactive() {
            Uri uri = this.mUri;
            if (uri != null) {
                SliceViewManagerWrapper sliceViewManagerWrapper = this.mSliceViewManager;
                SliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0 sliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0 = this.mSliceCallback;
                synchronized (sliceViewManagerWrapper.mListenerLookup) {
                    try {
                        SliceViewManagerBase$SliceListenerImpl sliceViewManagerBase$SliceListenerImpl = (SliceViewManagerBase$SliceListenerImpl) sliceViewManagerWrapper.mListenerLookup.remove(new Pair(uri, sliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0));
                        if (sliceViewManagerBase$SliceListenerImpl != null) {
                            sliceViewManagerBase$SliceListenerImpl.stopListening();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    static {
        SliceSpec sliceSpec = new SliceSpec("androidx.app.slice.BASIC", 1);
        SliceSpec sliceSpec2 = new SliceSpec("androidx.app.slice.LIST", 1);
        SUPPORTED_SPECS = new ArraySet(Arrays.asList(SliceSpecs.BASIC, SliceSpecs.LIST, SliceSpecs.LIST_V2, sliceSpec, sliceSpec2));
    }
}
