package com.android.systemui.communal.widgets;

import android.appwidget.AppWidgetEvent;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.IntentSender;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.UserHandle;
import android.widget.RemoteViews;
import com.android.systemui.communal.shared.model.CommunalWidgetContentModel;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface IGlanceableHubWidgetManagerService extends IInterface {
    public static final String DESCRIPTOR = "com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IGlanceableHubWidgetManagerService {
        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public void addWidget(ComponentName componentName, UserHandle userHandle, int i, IConfigureWidgetCallback iConfigureWidgetCallback) {
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public void addWidgetsListener(IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener) {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public void deleteWidget(int i) {
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public IntentSender getIntentSenderForConfigureActivity(int i) {
            return null;
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public void removeAppWidgetHostListener(int i) {
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public void removeWidgetsListener(IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener) {
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public void resizeWidget(int i, int i2, int[] iArr, int[] iArr2) {
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public void setAppWidgetHostListener(int i, IAppWidgetHostListener iAppWidgetHostListener) {
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public void updateWidgetOrder(int[] iArr, int[] iArr2) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface IAppWidgetHostListener extends IInterface {
        public static final String DESCRIPTOR = "com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IAppWidgetHostListener";

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public class Default implements IAppWidgetHostListener {
            @Override // android.os.IInterface
            public IBinder asBinder() {
                return null;
            }

            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IAppWidgetHostListener
            public AppWidgetEvent collectWidgetEvent() {
                return null;
            }

            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IAppWidgetHostListener
            public void onUpdateProviderInfo(AppWidgetProviderInfo appWidgetProviderInfo) {
            }

            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IAppWidgetHostListener
            public void onViewDataChanged(int i) {
            }

            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IAppWidgetHostListener
            public void updateAppWidget(RemoteViews remoteViews) {
            }

            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IAppWidgetHostListener
            public void updateAppWidgetDeferred(String str, int i) {
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public abstract class Stub extends Binder implements IAppWidgetHostListener {
            static final int TRANSACTION_collectWidgetEvent = 5;
            static final int TRANSACTION_onUpdateProviderInfo = 1;
            static final int TRANSACTION_onViewDataChanged = 4;
            static final int TRANSACTION_updateAppWidget = 2;
            static final int TRANSACTION_updateAppWidgetDeferred = 3;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            final class Proxy implements IAppWidgetHostListener {
                private IBinder mRemote;

                public Proxy(IBinder iBinder) {
                    this.mRemote = iBinder;
                }

                @Override // android.os.IInterface
                public IBinder asBinder() {
                    return this.mRemote;
                }

                @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IAppWidgetHostListener
                public AppWidgetEvent collectWidgetEvent() {
                    Parcel parcelObtain = Parcel.obtain(asBinder());
                    Parcel parcelObtain2 = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken(IAppWidgetHostListener.DESCRIPTOR);
                        this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        return (AppWidgetEvent) parcelObtain2.readTypedObject(AppWidgetEvent.CREATOR);
                    } finally {
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                }

                public final String getInterfaceDescriptor() {
                    return IAppWidgetHostListener.DESCRIPTOR;
                }

                @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IAppWidgetHostListener
                public void onUpdateProviderInfo(AppWidgetProviderInfo appWidgetProviderInfo) {
                    Parcel parcelObtain = Parcel.obtain(asBinder());
                    try {
                        parcelObtain.writeInterfaceToken(IAppWidgetHostListener.DESCRIPTOR);
                        parcelObtain.writeTypedObject(appWidgetProviderInfo, 0);
                        this.mRemote.transact(1, parcelObtain, null, 1);
                    } finally {
                        parcelObtain.recycle();
                    }
                }

                @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IAppWidgetHostListener
                public void onViewDataChanged(int i) {
                    Parcel parcelObtain = Parcel.obtain(asBinder());
                    try {
                        parcelObtain.writeInterfaceToken(IAppWidgetHostListener.DESCRIPTOR);
                        parcelObtain.writeInt(i);
                        this.mRemote.transact(4, parcelObtain, null, 1);
                    } finally {
                        parcelObtain.recycle();
                    }
                }

                @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IAppWidgetHostListener
                public void updateAppWidget(RemoteViews remoteViews) {
                    Parcel parcelObtain = Parcel.obtain(asBinder());
                    try {
                        parcelObtain.writeInterfaceToken(IAppWidgetHostListener.DESCRIPTOR);
                        parcelObtain.writeTypedObject(remoteViews, 0);
                        this.mRemote.transact(2, parcelObtain, null, 1);
                    } finally {
                        parcelObtain.recycle();
                    }
                }

                @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IAppWidgetHostListener
                public void updateAppWidgetDeferred(String str, int i) {
                    Parcel parcelObtain = Parcel.obtain(asBinder());
                    try {
                        parcelObtain.writeInterfaceToken(IAppWidgetHostListener.DESCRIPTOR);
                        parcelObtain.writeString(str);
                        parcelObtain.writeInt(i);
                        this.mRemote.transact(3, parcelObtain, null, 1);
                    } finally {
                        parcelObtain.recycle();
                    }
                }
            }

            public Stub() {
                attachInterface(this, IAppWidgetHostListener.DESCRIPTOR);
            }

            public static IAppWidgetHostListener asInterface(IBinder iBinder) {
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IAppWidgetHostListener.DESCRIPTOR);
                return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IAppWidgetHostListener)) ? new Proxy(iBinder) : (IAppWidgetHostListener) iInterfaceQueryLocalInterface;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this;
            }

            @Override // android.os.Binder
            public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
                if (i >= 1 && i <= 16777215) {
                    parcel.enforceInterface(IAppWidgetHostListener.DESCRIPTOR);
                }
                if (i == 1) {
                    AppWidgetProviderInfo appWidgetProviderInfo = (AppWidgetProviderInfo) parcel.readTypedObject(AppWidgetProviderInfo.CREATOR);
                    parcel.enforceNoDataAvail();
                    onUpdateProviderInfo(appWidgetProviderInfo);
                } else if (i == 2) {
                    RemoteViews remoteViews = (RemoteViews) parcel.readTypedObject(RemoteViews.CREATOR);
                    parcel.enforceNoDataAvail();
                    updateAppWidget(remoteViews);
                } else if (i == 3) {
                    String string = parcel.readString();
                    int i3 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    updateAppWidgetDeferred(string, i3);
                } else if (i == 4) {
                    int i4 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    onViewDataChanged(i4);
                } else {
                    if (i != 5) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    AppWidgetEvent appWidgetEventCollectWidgetEvent = collectWidgetEvent();
                    parcel2.writeNoException();
                    parcel2.writeTypedObject(appWidgetEventCollectWidgetEvent, 1);
                }
                return true;
            }
        }

        AppWidgetEvent collectWidgetEvent();

        void onUpdateProviderInfo(AppWidgetProviderInfo appWidgetProviderInfo);

        void onViewDataChanged(int i);

        void updateAppWidget(RemoteViews remoteViews);

        void updateAppWidgetDeferred(String str, int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface IConfigureWidgetCallback extends IInterface {
        public static final String DESCRIPTOR = "com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IConfigureWidgetCallback";

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public class Default implements IConfigureWidgetCallback {
            @Override // android.os.IInterface
            public IBinder asBinder() {
                return null;
            }

            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IConfigureWidgetCallback
            public void onConfigureWidget(int i, IResultReceiver iResultReceiver) {
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public interface IResultReceiver extends IInterface {
            public static final String DESCRIPTOR = "com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IConfigureWidgetCallback.IResultReceiver";

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public class Default implements IResultReceiver {
                @Override // android.os.IInterface
                public IBinder asBinder() {
                    return null;
                }

                @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IConfigureWidgetCallback.IResultReceiver
                public void onResult(boolean z) {
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public abstract class Stub extends Binder implements IResultReceiver {
                static final int TRANSACTION_onResult = 1;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                final class Proxy implements IResultReceiver {
                    private IBinder mRemote;

                    public Proxy(IBinder iBinder) {
                        this.mRemote = iBinder;
                    }

                    @Override // android.os.IInterface
                    public IBinder asBinder() {
                        return this.mRemote;
                    }

                    public final String getInterfaceDescriptor() {
                        return IResultReceiver.DESCRIPTOR;
                    }

                    @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IConfigureWidgetCallback.IResultReceiver
                    public void onResult(boolean z) {
                        Parcel parcelObtain = Parcel.obtain(asBinder());
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken(IResultReceiver.DESCRIPTOR);
                            parcelObtain.writeBoolean(z);
                            this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }
                }

                public Stub() {
                    attachInterface(this, IResultReceiver.DESCRIPTOR);
                }

                public static IResultReceiver asInterface(IBinder iBinder) {
                    if (iBinder == null) {
                        return null;
                    }
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IResultReceiver.DESCRIPTOR);
                    return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IResultReceiver)) ? new Proxy(iBinder) : (IResultReceiver) iInterfaceQueryLocalInterface;
                }

                @Override // android.os.IInterface
                public IBinder asBinder() {
                    return this;
                }

                @Override // android.os.Binder
                public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
                    if (i >= 1 && i <= 16777215) {
                        parcel.enforceInterface(IResultReceiver.DESCRIPTOR);
                    }
                    if (i != 1) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    boolean z = parcel.readBoolean();
                    parcel.enforceNoDataAvail();
                    onResult(z);
                    parcel2.writeNoException();
                    return true;
                }
            }

            void onResult(boolean z);
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public abstract class Stub extends Binder implements IConfigureWidgetCallback {
            static final int TRANSACTION_onConfigureWidget = 1;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            final class Proxy implements IConfigureWidgetCallback {
                private IBinder mRemote;

                public Proxy(IBinder iBinder) {
                    this.mRemote = iBinder;
                }

                @Override // android.os.IInterface
                public IBinder asBinder() {
                    return this.mRemote;
                }

                public final String getInterfaceDescriptor() {
                    return IConfigureWidgetCallback.DESCRIPTOR;
                }

                @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IConfigureWidgetCallback
                public void onConfigureWidget(int i, IResultReceiver iResultReceiver) {
                    Parcel parcelObtain = Parcel.obtain(asBinder());
                    try {
                        parcelObtain.writeInterfaceToken(IConfigureWidgetCallback.DESCRIPTOR);
                        parcelObtain.writeInt(i);
                        parcelObtain.writeStrongInterface(iResultReceiver);
                        this.mRemote.transact(1, parcelObtain, null, 1);
                    } finally {
                        parcelObtain.recycle();
                    }
                }
            }

            public Stub() {
                attachInterface(this, IConfigureWidgetCallback.DESCRIPTOR);
            }

            public static IConfigureWidgetCallback asInterface(IBinder iBinder) {
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IConfigureWidgetCallback.DESCRIPTOR);
                return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IConfigureWidgetCallback)) ? new Proxy(iBinder) : (IConfigureWidgetCallback) iInterfaceQueryLocalInterface;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this;
            }

            @Override // android.os.Binder
            public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
                if (i >= 1 && i <= 16777215) {
                    parcel.enforceInterface(IConfigureWidgetCallback.DESCRIPTOR);
                }
                if (i != 1) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                int i3 = parcel.readInt();
                IResultReceiver iResultReceiverAsInterface = IResultReceiver.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                onConfigureWidget(i3, iResultReceiverAsInterface);
                return true;
            }
        }

        void onConfigureWidget(int i, IResultReceiver iResultReceiver);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface IGlanceableHubWidgetsListener extends IInterface {
        public static final String DESCRIPTOR = "com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener";

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public class Default implements IGlanceableHubWidgetsListener {
            @Override // android.os.IInterface
            public IBinder asBinder() {
                return null;
            }

            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener
            public void onWidgetsUpdated(List<CommunalWidgetContentModel> list) {
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public abstract class Stub extends Binder implements IGlanceableHubWidgetsListener {
            static final int TRANSACTION_onWidgetsUpdated = 1;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            final class Proxy implements IGlanceableHubWidgetsListener {
                private IBinder mRemote;

                public Proxy(IBinder iBinder) {
                    this.mRemote = iBinder;
                }

                @Override // android.os.IInterface
                public IBinder asBinder() {
                    return this.mRemote;
                }

                public final String getInterfaceDescriptor() {
                    return IGlanceableHubWidgetsListener.DESCRIPTOR;
                }

                @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener
                public void onWidgetsUpdated(List<CommunalWidgetContentModel> list) {
                    Parcel parcelObtain = Parcel.obtain(asBinder());
                    try {
                        parcelObtain.writeInterfaceToken(IGlanceableHubWidgetsListener.DESCRIPTOR);
                        parcelObtain.writeTypedList(list, 0);
                        this.mRemote.transact(1, parcelObtain, null, 1);
                    } finally {
                        parcelObtain.recycle();
                    }
                }
            }

            public Stub() {
                attachInterface(this, IGlanceableHubWidgetsListener.DESCRIPTOR);
            }

            public static IGlanceableHubWidgetsListener asInterface(IBinder iBinder) {
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IGlanceableHubWidgetsListener.DESCRIPTOR);
                return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGlanceableHubWidgetsListener)) ? new Proxy(iBinder) : (IGlanceableHubWidgetsListener) iInterfaceQueryLocalInterface;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this;
            }

            @Override // android.os.Binder
            public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
                if (i >= 1 && i <= 16777215) {
                    parcel.enforceInterface(IGlanceableHubWidgetsListener.DESCRIPTOR);
                }
                if (i != 1) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(CommunalWidgetContentModel.CREATOR);
                parcel.enforceNoDataAvail();
                onWidgetsUpdated(arrayListCreateTypedArrayList);
                return true;
            }
        }

        void onWidgetsUpdated(List<CommunalWidgetContentModel> list);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IGlanceableHubWidgetManagerService {
        static final int TRANSACTION_addWidget = 5;
        static final int TRANSACTION_addWidgetsListener = 1;
        static final int TRANSACTION_deleteWidget = 6;
        static final int TRANSACTION_getIntentSenderForConfigureActivity = 9;
        static final int TRANSACTION_removeAppWidgetHostListener = 4;
        static final int TRANSACTION_removeWidgetsListener = 2;
        static final int TRANSACTION_resizeWidget = 8;
        static final int TRANSACTION_setAppWidgetHostListener = 3;
        static final int TRANSACTION_updateWidgetOrder = 7;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IGlanceableHubWidgetManagerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
            public void addWidget(ComponentName componentName, UserHandle userHandle, int i, IConfigureWidgetCallback iConfigureWidgetCallback) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IGlanceableHubWidgetManagerService.DESCRIPTOR);
                    parcelObtain.writeTypedObject(componentName, 0);
                    parcelObtain.writeTypedObject(userHandle, 0);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongInterface(iConfigureWidgetCallback);
                    this.mRemote.transact(5, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
            public void addWidgetsListener(IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IGlanceableHubWidgetManagerService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iGlanceableHubWidgetsListener);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
            public void deleteWidget(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IGlanceableHubWidgetManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(6, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
            public IntentSender getIntentSenderForConfigureActivity(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGlanceableHubWidgetManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (IntentSender) parcelObtain2.readTypedObject(IntentSender.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public final String getInterfaceDescriptor() {
                return IGlanceableHubWidgetManagerService.DESCRIPTOR;
            }

            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
            public void removeAppWidgetHostListener(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IGlanceableHubWidgetManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
            public void removeWidgetsListener(IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IGlanceableHubWidgetManagerService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iGlanceableHubWidgetsListener);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
            public void resizeWidget(int i, int i2, int[] iArr, int[] iArr2) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IGlanceableHubWidgetManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeIntArray(iArr);
                    parcelObtain.writeIntArray(iArr2);
                    this.mRemote.transact(8, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
            public void setAppWidgetHostListener(int i, IAppWidgetHostListener iAppWidgetHostListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IGlanceableHubWidgetManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongInterface(iAppWidgetHostListener);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
            public void updateWidgetOrder(int[] iArr, int[] iArr2) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IGlanceableHubWidgetManagerService.DESCRIPTOR);
                    parcelObtain.writeIntArray(iArr);
                    parcelObtain.writeIntArray(iArr2);
                    this.mRemote.transact(7, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IGlanceableHubWidgetManagerService.DESCRIPTOR);
        }

        public static IGlanceableHubWidgetManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IGlanceableHubWidgetManagerService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGlanceableHubWidgetManagerService)) ? new Proxy(iBinder) : (IGlanceableHubWidgetManagerService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IGlanceableHubWidgetManagerService.DESCRIPTOR);
            }
            switch (i) {
                case 1:
                    IGlanceableHubWidgetsListener iGlanceableHubWidgetsListenerAsInterface = IGlanceableHubWidgetsListener.Stub.asInterface(parcel.readStrongBinder());
                    parcel.enforceNoDataAvail();
                    addWidgetsListener(iGlanceableHubWidgetsListenerAsInterface);
                    return true;
                case 2:
                    IGlanceableHubWidgetsListener iGlanceableHubWidgetsListenerAsInterface2 = IGlanceableHubWidgetsListener.Stub.asInterface(parcel.readStrongBinder());
                    parcel.enforceNoDataAvail();
                    removeWidgetsListener(iGlanceableHubWidgetsListenerAsInterface2);
                    return true;
                case 3:
                    int i3 = parcel.readInt();
                    IAppWidgetHostListener iAppWidgetHostListenerAsInterface = IAppWidgetHostListener.Stub.asInterface(parcel.readStrongBinder());
                    parcel.enforceNoDataAvail();
                    setAppWidgetHostListener(i3, iAppWidgetHostListenerAsInterface);
                    return true;
                case 4:
                    int i4 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    removeAppWidgetHostListener(i4);
                    return true;
                case 5:
                    ComponentName componentName = (ComponentName) parcel.readTypedObject(ComponentName.CREATOR);
                    UserHandle userHandle = (UserHandle) parcel.readTypedObject(UserHandle.CREATOR);
                    int i5 = parcel.readInt();
                    IConfigureWidgetCallback iConfigureWidgetCallbackAsInterface = IConfigureWidgetCallback.Stub.asInterface(parcel.readStrongBinder());
                    parcel.enforceNoDataAvail();
                    addWidget(componentName, userHandle, i5, iConfigureWidgetCallbackAsInterface);
                    return true;
                case 6:
                    int i6 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    deleteWidget(i6);
                    return true;
                case 7:
                    int[] iArrCreateIntArray = parcel.createIntArray();
                    int[] iArrCreateIntArray2 = parcel.createIntArray();
                    parcel.enforceNoDataAvail();
                    updateWidgetOrder(iArrCreateIntArray, iArrCreateIntArray2);
                    return true;
                case 8:
                    int i7 = parcel.readInt();
                    int i8 = parcel.readInt();
                    int[] iArrCreateIntArray3 = parcel.createIntArray();
                    int[] iArrCreateIntArray4 = parcel.createIntArray();
                    parcel.enforceNoDataAvail();
                    resizeWidget(i7, i8, iArrCreateIntArray3, iArrCreateIntArray4);
                    return true;
                case 9:
                    int i9 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    IntentSender intentSenderForConfigureActivity = getIntentSenderForConfigureActivity(i9);
                    parcel2.writeNoException();
                    parcel2.writeTypedObject(intentSenderForConfigureActivity, 1);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void addWidget(ComponentName componentName, UserHandle userHandle, int i, IConfigureWidgetCallback iConfigureWidgetCallback);

    void addWidgetsListener(IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener);

    void deleteWidget(int i);

    IntentSender getIntentSenderForConfigureActivity(int i);

    void removeAppWidgetHostListener(int i);

    void removeWidgetsListener(IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener);

    void resizeWidget(int i, int i2, int[] iArr, int[] iArr2);

    void setAppWidgetHostListener(int i, IAppWidgetHostListener iAppWidgetHostListener);

    void updateWidgetOrder(int[] iArr, int[] iArr2);
}
