package androidx.databinding;

import androidx.databinding.Observable;
import androidx.databinding.PropertyChangeRegistry;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class CallbackRegistry implements Cloneable {
    public List mCallbacks;
    public long mFirst64Removed;
    public int mNotificationLevel;
    public PropertyChangeRegistry.AnonymousClass1 mNotifier;
    public long[] mRemainderRemoved;

    private void setRemovalBit(int i) {
        if (i < 64) {
            this.mFirst64Removed = (1 << i) | this.mFirst64Removed;
            return;
        }
        int i2 = (i / 64) - 1;
        long[] jArr = this.mRemainderRemoved;
        if (jArr == null) {
            this.mRemainderRemoved = new long[this.mCallbacks.size() / 64];
        } else if (jArr.length <= i2) {
            long[] jArr2 = new long[this.mCallbacks.size() / 64];
            long[] jArr3 = this.mRemainderRemoved;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.mRemainderRemoved = jArr2;
        }
        long[] jArr4 = this.mRemainderRemoved;
        jArr4[i2] = (1 << (i % 64)) | jArr4[i2];
    }

    public final Object clone() {
        CallbackRegistry callbackRegistry;
        CloneNotSupportedException e;
        synchronized (this) {
            try {
                callbackRegistry = (CallbackRegistry) super.clone();
            } catch (CloneNotSupportedException e2) {
                callbackRegistry = null;
                e = e2;
            }
            try {
                callbackRegistry.mFirst64Removed = 0L;
                callbackRegistry.mRemainderRemoved = null;
                callbackRegistry.mNotificationLevel = 0;
                callbackRegistry.mCallbacks = new ArrayList();
                int size = ((ArrayList) this.mCallbacks).size();
                for (int i = 0; i < size; i++) {
                    if (!isRemoved(i)) {
                        callbackRegistry.mCallbacks.add(((ArrayList) this.mCallbacks).get(i));
                    }
                }
            } catch (CloneNotSupportedException e3) {
                e = e3;
                e.printStackTrace();
                return callbackRegistry;
            }
        }
        return callbackRegistry;
    }

    public final boolean isRemoved(int i) {
        int i2;
        if (i < 64) {
            return (this.mFirst64Removed & (1 << i)) != 0;
        }
        long[] jArr = this.mRemainderRemoved;
        if (jArr != null && (i2 = (i / 64) - 1) < jArr.length) {
            return ((1 << (i % 64)) & jArr[i2]) != 0;
        }
        return false;
    }

    public final synchronized void notifyCallbacks(BaseObservable baseObservable, int i) {
        try {
            try {
                this.mNotificationLevel++;
                int size = ((ArrayList) this.mCallbacks).size();
                int length = this.mRemainderRemoved == null ? -1 : r0.length - 1;
                notifyRemainder(baseObservable, i, length);
                notifyCallbacks(baseObservable, i, (length + 2) * 64, size, 0L);
                int i2 = this.mNotificationLevel - 1;
                this.mNotificationLevel = i2;
                if (i2 == 0) {
                    long[] jArr = this.mRemainderRemoved;
                    if (jArr != null) {
                        for (int length2 = jArr.length - 1; length2 >= 0; length2--) {
                            long j = this.mRemainderRemoved[length2];
                            if (j != 0) {
                                removeRemovedCallbacks((length2 + 1) * 64, j);
                                this.mRemainderRemoved[length2] = 0;
                            }
                        }
                    }
                    long j2 = this.mFirst64Removed;
                    if (j2 != 0) {
                        removeRemovedCallbacks(0, j2);
                        this.mFirst64Removed = 0L;
                    }
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void notifyRemainder(BaseObservable baseObservable, int i, int i2) {
        if (i2 < 0) {
            notifyCallbacks(baseObservable, i, 0, Math.min(64, ((ArrayList) this.mCallbacks).size()), this.mFirst64Removed);
            return;
        }
        long j = this.mRemainderRemoved[i2];
        int i3 = (i2 + 1) * 64;
        int iMin = Math.min(((ArrayList) this.mCallbacks).size(), i3 + 64);
        notifyRemainder(baseObservable, i, i2 - 1);
        notifyCallbacks(baseObservable, i, i3, iMin, j);
    }

    public final synchronized void remove(Observable.OnPropertyChangedCallback onPropertyChangedCallback) {
        try {
            int i = this.mNotificationLevel;
            List list = this.mCallbacks;
            if (i == 0) {
                list.remove(onPropertyChangedCallback);
            } else {
                int iLastIndexOf = list.lastIndexOf(onPropertyChangedCallback);
                if (iLastIndexOf >= 0) {
                    setRemovalBit(iLastIndexOf);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void removeRemovedCallbacks(int i, long j) {
        long j2 = Long.MIN_VALUE;
        for (int i2 = i + 63; i2 >= i; i2--) {
            if ((j & j2) != 0) {
                this.mCallbacks.remove(i2);
            }
            j2 >>>= 1;
        }
    }

    public final void notifyCallbacks(BaseObservable baseObservable, int i, int i2, int i3, long j) {
        long j2 = 1;
        while (i2 < i3) {
            if ((j & j2) == 0) {
                PropertyChangeRegistry.AnonymousClass1 anonymousClass1 = this.mNotifier;
                Object obj = ((ArrayList) this.mCallbacks).get(i2);
                anonymousClass1.getClass();
                ((Observable.OnPropertyChangedCallback) obj).onPropertyChanged(baseObservable, i);
            }
            j2 <<= 1;
            i2++;
        }
    }
}
