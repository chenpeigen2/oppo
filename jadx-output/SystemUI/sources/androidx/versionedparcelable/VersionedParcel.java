package androidx.versionedparcelable;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.SimpleArrayMap;
import androidx.remotecallback.CallbackHandlerRegistry$$ExternalSyntheticOutline0;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class VersionedParcel {
    public SimpleArrayMap mParcelizerCache;
    public SimpleArrayMap mReadCache;
    public SimpleArrayMap mWriteCache;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.versionedparcelable.VersionedParcel$1, reason: invalid class name */
    public final class AnonymousClass1 extends ObjectInputStream {
        @Override // java.io.ObjectInputStream
        public final Class resolveClass(ObjectStreamClass objectStreamClass) throws ClassNotFoundException {
            Class<?> cls = Class.forName(objectStreamClass.getName(), false, AnonymousClass1.class.getClassLoader());
            return cls != null ? cls : super.resolveClass(objectStreamClass);
        }
    }

    public abstract VersionedParcelParcel createSubParcel();

    public final Class findParcelClass(Class cls) throws ClassNotFoundException {
        SimpleArrayMap simpleArrayMap = this.mParcelizerCache;
        Class cls2 = (Class) simpleArrayMap.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(CallbackHandlerRegistry$$ExternalSyntheticOutline0.m(cls.getPackage().getName(), ".", cls.getSimpleName(), "Parcelizer"), false, cls.getClassLoader());
        simpleArrayMap.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method getReadMethod(String str) throws NoSuchMethodException, SecurityException {
        SimpleArrayMap simpleArrayMap = this.mReadCache;
        Method method = (Method) simpleArrayMap.get(str);
        if (method != null) {
            return method;
        }
        Method declaredMethod = Class.forName(str, true, VersionedParcel.class.getClassLoader()).getDeclaredMethod("read", VersionedParcel.class);
        simpleArrayMap.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Method getWriteMethod(Class cls) throws NoSuchMethodException, SecurityException {
        SimpleArrayMap simpleArrayMap = this.mWriteCache;
        Method method = (Method) simpleArrayMap.get(cls.getName());
        if (method != null) {
            return method;
        }
        Method declaredMethod = findParcelClass(cls).getDeclaredMethod("write", cls, VersionedParcel.class);
        simpleArrayMap.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public final Object[] readArray(int i, Object[] objArr) {
        byte[] bArr;
        Serializable serializable;
        if (!readField(i)) {
            return objArr;
        }
        VersionedParcelParcel versionedParcelParcel = (VersionedParcelParcel) this;
        int i2 = versionedParcelParcel.mParcel.readInt();
        if (i2 >= 0) {
            ArrayList arrayList = new ArrayList(i2);
            if (i2 != 0) {
                int i3 = versionedParcelParcel.mParcel.readInt();
                if (i2 >= 0) {
                    if (i3 == 1) {
                        while (i2 > 0) {
                            arrayList.add(readVersionedParcelable());
                            i2--;
                        }
                    } else if (i3 == 2) {
                        while (i2 > 0) {
                            arrayList.add(versionedParcelParcel.mParcel.readParcelable(VersionedParcelParcel.class.getClassLoader()));
                            i2--;
                        }
                    } else if (i3 == 3) {
                        while (i2 > 0) {
                            String string = versionedParcelParcel.mParcel.readString();
                            if (string == null) {
                                serializable = null;
                            } else {
                                int i4 = versionedParcelParcel.mParcel.readInt();
                                if (i4 < 0) {
                                    bArr = null;
                                } else {
                                    bArr = new byte[i4];
                                    versionedParcelParcel.mParcel.readByteArray(bArr);
                                }
                                try {
                                    serializable = (Serializable) new AnonymousClass1(new ByteArrayInputStream(bArr)).readObject();
                                } catch (IOException e) {
                                    Status$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Unable to read Serializable object (name = ", string, ")"), e);
                                    return null;
                                } catch (ClassNotFoundException e2) {
                                    Status$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Unable to read Serializable object (name = ", string, ")"), e2);
                                    return null;
                                }
                            }
                            arrayList.add(serializable);
                            i2--;
                        }
                    } else if (i3 == 4) {
                        while (i2 > 0) {
                            arrayList.add(versionedParcelParcel.mParcel.readString());
                            i2--;
                        }
                    } else if (i3 == 5) {
                        while (i2 > 0) {
                            arrayList.add(versionedParcelParcel.mParcel.readStrongBinder());
                            i2--;
                        }
                    }
                }
            }
            return arrayList.toArray(objArr);
        }
        return null;
    }

    public abstract boolean readField(int i);

    public final int readInt(int i, int i2) {
        return !readField(i2) ? i : ((VersionedParcelParcel) this).mParcel.readInt();
    }

    public final Parcelable readParcelable(Parcelable parcelable, int i) {
        return !readField(i) ? parcelable : ((VersionedParcelParcel) this).mParcel.readParcelable(VersionedParcelParcel.class.getClassLoader());
    }

    public final String readString(int i, String str) {
        return !readField(i) ? str : ((VersionedParcelParcel) this).mParcel.readString();
    }

    public final VersionedParcelable readVersionedParcelable() {
        String string = ((VersionedParcelParcel) this).mParcel.readString();
        if (string == null) {
            return null;
        }
        try {
            return (VersionedParcelable) getReadMethod(string).invoke(null, createSubParcel());
        } catch (ClassNotFoundException e) {
            Status$$ExternalSyntheticBUOutline0.m(e);
            return null;
        } catch (IllegalAccessException e2) {
            Status$$ExternalSyntheticBUOutline0.m(e2);
            return null;
        } catch (NoSuchMethodException e3) {
            Status$$ExternalSyntheticBUOutline0.m(e3);
            return null;
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            Status$$ExternalSyntheticBUOutline0.m(e4);
            return null;
        }
    }

    public abstract void setOutputField(int i);

    public final void writeArray(int i, Object[] objArr) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        int i2;
        setOutputField(i);
        if (objArr == null) {
            writeInt(-1);
            return;
        }
        int length = objArr.length;
        writeInt(length);
        if (length > 0) {
            int i3 = 0;
            Object obj = objArr[0];
            if (obj instanceof String) {
                i2 = 4;
            } else if (obj instanceof Parcelable) {
                i2 = 2;
            } else if (obj instanceof VersionedParcelable) {
                i2 = 1;
            } else if (obj instanceof Serializable) {
                i2 = 3;
            } else if (obj instanceof IBinder) {
                i2 = 5;
            } else if (obj instanceof Integer) {
                i2 = 7;
            } else {
                if (!(obj instanceof Float)) {
                    Path$$ExternalSyntheticBUOutline0.m(obj.getClass().getName().concat(" cannot be VersionedParcelled"));
                    return;
                }
                i2 = 8;
            }
            writeInt(i2);
            if (i2 == 1) {
                while (i3 < length) {
                    writeVersionedParcelable((VersionedParcelable) objArr[i3]);
                    i3++;
                }
                return;
            }
            if (i2 == 2) {
                for (Object obj2 : objArr) {
                    ((VersionedParcelParcel) this).mParcel.writeParcelable((Parcelable) obj2, 0);
                }
                return;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    while (i3 < length) {
                        writeString((String) objArr[i3]);
                        i3++;
                    }
                    return;
                } else {
                    if (i2 != 5) {
                        return;
                    }
                    while (i3 < length) {
                        ((VersionedParcelParcel) this).mParcel.writeStrongBinder((IBinder) objArr[i3]);
                        i3++;
                    }
                    return;
                }
            }
            while (i3 < length) {
                Serializable serializable = (Serializable) objArr[i3];
                if (serializable == null) {
                    writeString(null);
                } else {
                    String name = serializable.getClass().getName();
                    writeString(name);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                        objectOutputStream.writeObject(serializable);
                        objectOutputStream.close();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        VersionedParcelParcel versionedParcelParcel = (VersionedParcelParcel) this;
                        Parcel parcel = versionedParcelParcel.mParcel;
                        if (byteArray != null) {
                            parcel.writeInt(byteArray.length);
                            versionedParcelParcel.mParcel.writeByteArray(byteArray);
                        } else {
                            parcel.writeInt(-1);
                        }
                    } catch (IOException e) {
                        Status$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("VersionedParcelable encountered IOException writing serializable object (name = ", name, ")"), e);
                        return;
                    }
                }
                i3++;
            }
        }
    }

    public abstract void writeInt(int i);

    public final void writeInt(int i, int i2) {
        setOutputField(i2);
        writeInt(i);
    }

    public final void writeParcelable(Parcelable parcelable, int i) {
        setOutputField(i);
        ((VersionedParcelParcel) this).mParcel.writeParcelable(parcelable, 0);
    }

    public final void writeString(int i, String str) {
        setOutputField(i);
        writeString(str);
    }

    public abstract void writeString(String str);

    public final void writeVersionedParcelable(VersionedParcelable versionedParcelable) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (versionedParcelable == null) {
            writeString(null);
            return;
        }
        try {
            writeString(findParcelClass(versionedParcelable.getClass()).getName());
            VersionedParcelParcel versionedParcelParcelCreateSubParcel = createSubParcel();
            try {
                getWriteMethod(versionedParcelable.getClass()).invoke(null, versionedParcelable, versionedParcelParcelCreateSubParcel);
                versionedParcelParcelCreateSubParcel.closeField();
            } catch (ClassNotFoundException e) {
                Status$$ExternalSyntheticBUOutline0.m(e);
            } catch (IllegalAccessException e2) {
                Status$$ExternalSyntheticBUOutline0.m(e2);
            } catch (NoSuchMethodException e3) {
                Status$$ExternalSyntheticBUOutline0.m(e3);
            } catch (InvocationTargetException e4) {
                Throwable cause = e4.getCause();
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                Status$$ExternalSyntheticBUOutline0.m(e4);
            }
        } catch (ClassNotFoundException e5) {
            Status$$ExternalSyntheticBUOutline0.m(versionedParcelable.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
