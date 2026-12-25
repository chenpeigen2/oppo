package androidx.lifecycle;

import androidx.arch.core.internal.SafeIterableMap;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class MediatorLiveData extends MutableLiveData {
    public final SafeIterableMap mSources;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Source implements Observer {
        public LiveData mLiveData;
        public Observer mObserver;
        public int mVersion;

        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            int i = this.mVersion;
            LiveData liveData = this.mLiveData;
            if (i != liveData.getVersion()) {
                this.mVersion = liveData.getVersion();
                this.mObserver.onChanged(obj);
            }
        }

        public final void plug() {
            this.mLiveData.observeForever(this);
        }
    }

    public MediatorLiveData() {
        this.mSources = new SafeIterableMap();
    }

    public final void addSource(LiveData liveData, Observer observer) {
        if (liveData == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("source cannot be null");
            return;
        }
        Source source = new Source();
        source.mVersion = -1;
        source.mLiveData = liveData;
        source.mObserver = observer;
        VarHandle.storeStoreFence();
        Source source2 = (Source) this.mSources.putIfAbsent(liveData, source);
        if (source2 != null && source2.mObserver != observer) {
            Path$$ExternalSyntheticBUOutline0.m("This source was already added with the different observer");
        } else if (source2 == null && this.mActiveCount > 0) {
            source.plug();
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        Iterator it = this.mSources.iterator();
        while (true) {
            SafeIterableMap.AscendingIterator ascendingIterator = (SafeIterableMap.AscendingIterator) it;
            if (!ascendingIterator.hasNext()) {
                return;
            } else {
                ((Source) ((Map.Entry) ascendingIterator.next()).getValue()).plug();
            }
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        Iterator it = this.mSources.iterator();
        while (true) {
            SafeIterableMap.AscendingIterator ascendingIterator = (SafeIterableMap.AscendingIterator) it;
            if (!ascendingIterator.hasNext()) {
                return;
            }
            Source source = (Source) ((Map.Entry) ascendingIterator.next()).getValue();
            source.mLiveData.removeObserver(source);
        }
    }

    public MediatorLiveData(Object obj) {
        super(obj);
        this.mSources = new SafeIterableMap();
    }
}
