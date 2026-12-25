package com.android.app.displaylib;

import android.view.Display;
import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DisplayRepository {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PendingDisplay {
        Object disable(Continuation continuation);

        Object enable(Continuation continuation);

        ExternalDisplayConnectionType getConnectionType();

        int getId();

        Object ignore(Continuation continuation);

        Object updateConnectionPreference(ExternalDisplayConnectionType externalDisplayConnectionType, Continuation continuation);
    }

    boolean containsDisplay(int i);

    default Display getCachedDisplay(int i) {
        Object next;
        Iterator it = ((Iterable) getDisplays().getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Display) next).getDisplayId() == i) {
                break;
            }
        }
        return (Display) next;
    }

    StateFlow getDefaultDisplayOff();

    StateFlow getDefaultDisplayType();

    Display getDisplay(int i);

    Flow getDisplayAdditionEvent();

    Flow getDisplayChangeEvent();

    StateFlow getDisplayIds();

    Flow getDisplayRemovalEvent();

    StateFlow getDisplays();

    Flow getPendingDisplay();

    StateFlow isMirroringEnabled();
}
