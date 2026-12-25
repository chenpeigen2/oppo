package androidx.car.app.connection;

import android.content.Context;
import androidx.car.app.connection.CarConnectionTypeLiveData.CarConnectionBroadcastReceiver;
import androidx.car.app.connection.CarConnectionTypeLiveData.CarConnectionQueryHandler;
import androidx.lifecycle.LiveData;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CarConnection {
    public final LiveData mConnectionTypeLiveData;

    public CarConnection(Context context) {
        LiveData automotiveCarConnectionTypeLiveData;
        Objects.requireNonNull(context);
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            automotiveCarConnectionTypeLiveData = new AutomotiveCarConnectionTypeLiveData();
        } else {
            CarConnectionTypeLiveData carConnectionTypeLiveData = new CarConnectionTypeLiveData();
            carConnectionTypeLiveData.mContext = context;
            carConnectionTypeLiveData.mQueryHandler = carConnectionTypeLiveData.new CarConnectionQueryHandler(context.getContentResolver());
            carConnectionTypeLiveData.mBroadcastReceiver = carConnectionTypeLiveData.new CarConnectionBroadcastReceiver();
            VarHandle.storeStoreFence();
            automotiveCarConnectionTypeLiveData = carConnectionTypeLiveData;
        }
        this.mConnectionTypeLiveData = automotiveCarConnectionTypeLiveData;
    }

    public LiveData getType() {
        return this.mConnectionTypeLiveData;
    }
}
