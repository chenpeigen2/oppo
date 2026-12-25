package androidx.databinding;

import androidx.databinding.Observable;
import androidx.databinding.PropertyChangeRegistry;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class BaseObservable implements Observable {
    private transient PropertyChangeRegistry mCallbacks;

    public void addOnPropertyChangedCallback(Observable.OnPropertyChangedCallback onPropertyChangedCallback) {
        synchronized (this) {
            try {
                if (this.mCallbacks == null) {
                    PropertyChangeRegistry.AnonymousClass1 anonymousClass1 = PropertyChangeRegistry.NOTIFIER_CALLBACK;
                    PropertyChangeRegistry propertyChangeRegistry = new PropertyChangeRegistry();
                    propertyChangeRegistry.mCallbacks = new ArrayList();
                    propertyChangeRegistry.mFirst64Removed = 0L;
                    propertyChangeRegistry.mNotifier = anonymousClass1;
                    this.mCallbacks = propertyChangeRegistry;
                }
            } finally {
            }
        }
        PropertyChangeRegistry propertyChangeRegistry2 = this.mCallbacks;
        synchronized (propertyChangeRegistry2) {
            try {
                if (onPropertyChangedCallback == null) {
                    throw new IllegalArgumentException("callback cannot be null");
                }
                int iLastIndexOf = propertyChangeRegistry2.mCallbacks.lastIndexOf(onPropertyChangedCallback);
                if (iLastIndexOf < 0 || propertyChangeRegistry2.isRemoved(iLastIndexOf)) {
                    propertyChangeRegistry2.mCallbacks.add(onPropertyChangedCallback);
                }
            } finally {
            }
        }
    }

    public void notifyChange() {
        synchronized (this) {
            try {
                PropertyChangeRegistry propertyChangeRegistry = this.mCallbacks;
                if (propertyChangeRegistry == null) {
                    return;
                }
                propertyChangeRegistry.notifyCallbacks(this, 0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void notifyPropertyChanged(int i) {
        synchronized (this) {
            try {
                PropertyChangeRegistry propertyChangeRegistry = this.mCallbacks;
                if (propertyChangeRegistry == null) {
                    return;
                }
                propertyChangeRegistry.notifyCallbacks(this, i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeOnPropertyChangedCallback(Observable.OnPropertyChangedCallback onPropertyChangedCallback) {
        synchronized (this) {
            try {
                PropertyChangeRegistry propertyChangeRegistry = this.mCallbacks;
                if (propertyChangeRegistry == null) {
                    return;
                }
                propertyChangeRegistry.remove(onPropertyChangedCallback);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
