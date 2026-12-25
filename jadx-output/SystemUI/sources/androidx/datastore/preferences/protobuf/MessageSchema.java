package androidx.datastore.preferences.protobuf;

import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.datastore.preferences.protobuf.Internal;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Internal$$ExternalSyntheticBUOutline0;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MessageSchema implements Schema {
    public static final int[] EMPTY_INT_ARRAY = new int[0];
    public static final Unsafe UNSAFE = UnsafeUtil.getUnsafe();
    public int[] buffer;
    public int checkInitializedCount;
    public MessageLite defaultInstance;
    public int[] intArray;
    public ListFieldSchemaLite listFieldSchema;
    public boolean lite;
    public MapFieldSchemaLite mapFieldSchema;
    public int maxFieldNumber;
    public int minFieldNumber;
    public NewInstanceSchemaLite newInstanceSchema;
    public Object[] objects;
    public int repeatedFieldOffsetStart;
    public UnknownFieldSchema unknownFieldSchema;

    public static boolean isMutable(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).isMutable();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x027e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.datastore.preferences.protobuf.MessageSchema newSchema(androidx.datastore.preferences.protobuf.MessageInfo r32, androidx.datastore.preferences.protobuf.NewInstanceSchemaLite r33, androidx.datastore.preferences.protobuf.ListFieldSchemaLite r34, androidx.datastore.preferences.protobuf.UnknownFieldSchema r35, androidx.datastore.preferences.protobuf.ExtensionSchemaLite r36, androidx.datastore.preferences.protobuf.MapFieldSchemaLite r37) {
        /*
            Method dump skipped, instructions count: 1038
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.MessageSchema.newSchema(androidx.datastore.preferences.protobuf.MessageInfo, androidx.datastore.preferences.protobuf.NewInstanceSchemaLite, androidx.datastore.preferences.protobuf.ListFieldSchemaLite, androidx.datastore.preferences.protobuf.UnknownFieldSchema, androidx.datastore.preferences.protobuf.ExtensionSchemaLite, androidx.datastore.preferences.protobuf.MapFieldSchemaLite):androidx.datastore.preferences.protobuf.MessageSchema");
    }

    public static long offset(int i) {
        return i & 1048575;
    }

    public static int oneofIntAt(Object obj, long j) {
        return ((Integer) UnsafeUtil.getObject(obj, j)).intValue();
    }

    public static long oneofLongAt(Object obj, long j) {
        return ((Long) UnsafeUtil.getObject(obj, j)).longValue();
    }

    public static Field reflectField(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("Field ", str, " for ");
            sbM.append(cls.getName());
            sbM.append(" not found. Known fields are ");
            sbM.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbM.toString(), e);
        }
    }

    public static int type(int i) {
        return (i & 267386880) >>> 20;
    }

    public final boolean arePresentForEquals(GeneratedMessageLite generatedMessageLite, GeneratedMessageLite generatedMessageLite2, int i) {
        return isFieldPresent(generatedMessageLite, i) == isFieldPresent(generatedMessageLite2, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    @Override // androidx.datastore.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(androidx.datastore.preferences.protobuf.GeneratedMessageLite r13, androidx.datastore.preferences.protobuf.GeneratedMessageLite r14) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.MessageSchema.equals(androidx.datastore.preferences.protobuf.GeneratedMessageLite, androidx.datastore.preferences.protobuf.GeneratedMessageLite):boolean");
    }

    public final void filterMapUnknownEnumValues(int i, Object obj, Object obj2) {
        int i2 = this.buffer[i];
        if (UnsafeUtil.getObject(obj, typeAndOffsetAt(i) & 1048575) == null) {
            return;
        }
        getEnumFieldVerifier(i);
    }

    public final void getEnumFieldVerifier(int i) {
        if (this.objects[((i / 3) * 2) + 1] == null) {
            return;
        }
        Status$$ExternalSyntheticBUOutline0.m();
    }

    public final Schema getMessageFieldSchema(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.objects;
        Schema schema = (Schema) objArr[i2];
        if (schema != null) {
            return schema;
        }
        Schema schemaSchemaFor = Protobuf.getInstance().schemaFor((Class) objArr[i2 + 1]);
        objArr[i2] = schemaSchemaFor;
        return schemaSchemaFor;
    }

    public int getSchemaSize() {
        return this.buffer.length * 3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0640 A[PHI: r22 r24 r26
  0x0640: PHI (r22v35 int) = 
  (r22v21 int)
  (r22v22 int)
  (r22v23 int)
  (r22v27 int)
  (r22v29 int)
  (r22v30 int)
  (r22v31 int)
  (r22v34 int)
  (r22v36 int)
 binds: [B:284:0x0844, B:280:0x0824, B:276:0x0804, B:250:0x0754, B:236:0x06e4, B:232:0x06c4, B:228:0x06a6, B:221:0x0662, B:215:0x063e] A[DONT_GENERATE, DONT_INLINE]
  0x0640: PHI (r24v19 int) = 
  (r24v2 int)
  (r24v3 int)
  (r24v4 int)
  (r24v8 int)
  (r24v10 int)
  (r24v11 int)
  (r24v12 int)
  (r24v16 int)
  (r24v20 int)
 binds: [B:284:0x0844, B:280:0x0824, B:276:0x0804, B:250:0x0754, B:236:0x06e4, B:232:0x06c4, B:228:0x06a6, B:221:0x0662, B:215:0x063e] A[DONT_GENERATE, DONT_INLINE]
  0x0640: PHI (r26v18 int) = 
  (r26v2 int)
  (r26v3 int)
  (r26v4 int)
  (r26v8 int)
  (r26v10 int)
  (r26v11 int)
  (r26v12 int)
  (r26v15 int)
  (r26v19 int)
 binds: [B:284:0x0844, B:280:0x0824, B:276:0x0804, B:250:0x0754, B:236:0x06e4, B:232:0x06c4, B:228:0x06a6, B:221:0x0662, B:215:0x063e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:361:0x035d A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getSerializedSize(androidx.datastore.preferences.protobuf.GeneratedMessageLite r31) {
        /*
            Method dump skipped, instructions count: 2844
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.MessageSchema.getSerializedSize(androidx.datastore.preferences.protobuf.GeneratedMessageLite):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d7 A[PHI: r3
  0x00d7: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x01f0, B:41:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.datastore.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int hashCode(androidx.datastore.preferences.protobuf.GeneratedMessageLite r12) {
        /*
            Method dump skipped, instructions count: 748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.MessageSchema.hashCode(androidx.datastore.preferences.protobuf.GeneratedMessageLite):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f1 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isFieldPresent(java.lang.Object r8, int r9) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.MessageSchema.isFieldPresent(java.lang.Object, int):boolean");
    }

    @Override // androidx.datastore.preferences.protobuf.Schema
    public final boolean isInitialized(Object obj) {
        int i;
        int i2;
        int i3;
        int[] iArr = this.buffer;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.checkInitializedCount) {
            int i7 = this.intArray[i6];
            int i8 = iArr[i7];
            int iTypeAndOffsetAt = typeAndOffsetAt(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = UNSAFE.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i5;
                i = i10;
            } else {
                int i12 = i5;
                i = i4;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & iTypeAndOffsetAt) == 0 || isFieldPresent(obj, i2, i, i3, i11)) {
                int iType = type(iTypeAndOffsetAt);
                if (iType != 9 && iType != 17) {
                    if (iType != 27) {
                        if (iType == 60 || iType == 68) {
                            if (!isOneofPresent(obj, i8, i2) || getMessageFieldSchema(i2).isInitialized(UnsafeUtil.getObject(obj, iTypeAndOffsetAt & 1048575))) {
                                i6++;
                                i4 = i;
                                i5 = i3;
                            }
                        } else if (iType != 49) {
                            if (iType != 50) {
                                continue;
                            } else {
                                MapFieldSchemaLite mapFieldSchemaLite = this.mapFieldSchema;
                                Object object = UnsafeUtil.getObject(obj, iTypeAndOffsetAt & 1048575);
                                mapFieldSchemaLite.getClass();
                                MapFieldLite mapFieldLite = (MapFieldLite) object;
                                if (!mapFieldLite.isEmpty() && ((MapEntryLite) this.objects[(i2 / 3) * 2]).getMetadata().valueType.getJavaType() == WireFormat$JavaType.MESSAGE) {
                                    Schema schemaSchemaFor = null;
                                    for (Object obj2 : mapFieldLite.values()) {
                                        if (schemaSchemaFor == null) {
                                            schemaSchemaFor = Protobuf.getInstance().schemaFor(obj2.getClass());
                                        }
                                        if (!schemaSchemaFor.isInitialized(obj2)) {
                                        }
                                    }
                                }
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        }
                    }
                    List list = (List) UnsafeUtil.getObject(obj, iTypeAndOffsetAt & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        Schema messageFieldSchema = getMessageFieldSchema(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (messageFieldSchema.isInitialized(list.get(i13))) {
                            }
                        }
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                } else if (!isFieldPresent(obj, i2, i, i3, i11) || getMessageFieldSchema(i2).isInitialized(UnsafeUtil.getObject(obj, iTypeAndOffsetAt & 1048575))) {
                    i6++;
                    i4 = i;
                    i5 = i3;
                }
            }
            return false;
        }
        return true;
    }

    public final boolean isOneofPresent(Object obj, int i, int i2) {
        return UnsafeUtil.getInt(obj, (long) (this.buffer[i2 + 2] & 1048575)) == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    @Override // androidx.datastore.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void makeImmutable(java.lang.Object r10) {
        /*
            r9 = this;
            int[] r0 = r9.buffer
            boolean r1 = isMutable(r10)
            if (r1 != 0) goto La
            goto La6
        La:
            boolean r1 = r10 instanceof androidx.datastore.preferences.protobuf.GeneratedMessageLite
            r2 = 0
            if (r1 == 0) goto L1d
            r1 = r10
            androidx.datastore.preferences.protobuf.GeneratedMessageLite r1 = (androidx.datastore.preferences.protobuf.GeneratedMessageLite) r1
            r3 = 2147483647(0x7fffffff, float:NaN)
            r1.setMemoizedSerializedSize(r3)
            r1.memoizedHashCode = r2
            r1.markImmutable()
        L1d:
            int r1 = r0.length
            r3 = r2
        L1f:
            if (r3 >= r1) goto L95
            int r4 = r9.typeAndOffsetAt(r3)
            r5 = 1048575(0xfffff, float:1.469367E-39)
            r5 = r5 & r4
            long r5 = (long) r5
            int r4 = type(r4)
            r7 = 9
            if (r4 == r7) goto L7f
            r7 = 60
            if (r4 == r7) goto L69
            r7 = 68
            if (r4 == r7) goto L69
            switch(r4) {
                case 17: goto L7f;
                case 18: goto L55;
                case 19: goto L55;
                case 20: goto L55;
                case 21: goto L55;
                case 22: goto L55;
                case 23: goto L55;
                case 24: goto L55;
                case 25: goto L55;
                case 26: goto L55;
                case 27: goto L55;
                case 28: goto L55;
                case 29: goto L55;
                case 30: goto L55;
                case 31: goto L55;
                case 32: goto L55;
                case 33: goto L55;
                case 34: goto L55;
                case 35: goto L55;
                case 36: goto L55;
                case 37: goto L55;
                case 38: goto L55;
                case 39: goto L55;
                case 40: goto L55;
                case 41: goto L55;
                case 42: goto L55;
                case 43: goto L55;
                case 44: goto L55;
                case 45: goto L55;
                case 46: goto L55;
                case 47: goto L55;
                case 48: goto L55;
                case 49: goto L55;
                case 50: goto L3e;
                default: goto L3d;
            }
        L3d:
            goto L92
        L3e:
            sun.misc.Unsafe r4 = androidx.datastore.preferences.protobuf.MessageSchema.UNSAFE
            java.lang.Object r7 = r4.getObject(r10, r5)
            if (r7 == 0) goto L92
            androidx.datastore.preferences.protobuf.MapFieldSchemaLite r8 = r9.mapFieldSchema
            r8.getClass()
            r8 = r7
            androidx.datastore.preferences.protobuf.MapFieldLite r8 = (androidx.datastore.preferences.protobuf.MapFieldLite) r8
            r8.makeImmutable()
            r4.putObject(r10, r5, r7)
            goto L92
        L55:
            androidx.datastore.preferences.protobuf.ListFieldSchemaLite r4 = r9.listFieldSchema
            r4.getClass()
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.UnsafeUtil.getObject(r10, r5)
            androidx.datastore.preferences.protobuf.Internal$ProtobufList r4 = (androidx.datastore.preferences.protobuf.Internal.ProtobufList) r4
            androidx.datastore.preferences.protobuf.AbstractProtobufList r4 = (androidx.datastore.preferences.protobuf.AbstractProtobufList) r4
            boolean r5 = r4.isMutable
            if (r5 == 0) goto L92
            r4.isMutable = r2
            goto L92
        L69:
            r4 = r0[r3]
            boolean r4 = r9.isOneofPresent(r10, r4, r3)
            if (r4 == 0) goto L92
            androidx.datastore.preferences.protobuf.Schema r4 = r9.getMessageFieldSchema(r3)
            sun.misc.Unsafe r7 = androidx.datastore.preferences.protobuf.MessageSchema.UNSAFE
            java.lang.Object r5 = r7.getObject(r10, r5)
            r4.makeImmutable(r5)
            goto L92
        L7f:
            boolean r4 = r9.isFieldPresent(r10, r3)
            if (r4 == 0) goto L92
            androidx.datastore.preferences.protobuf.Schema r4 = r9.getMessageFieldSchema(r3)
            sun.misc.Unsafe r7 = androidx.datastore.preferences.protobuf.MessageSchema.UNSAFE
            java.lang.Object r5 = r7.getObject(r10, r5)
            r4.makeImmutable(r5)
        L92:
            int r3 = r3 + 3
            goto L1f
        L95:
            androidx.datastore.preferences.protobuf.UnknownFieldSchema r9 = r9.unknownFieldSchema
            androidx.datastore.preferences.protobuf.UnknownFieldSetLiteSchema r9 = (androidx.datastore.preferences.protobuf.UnknownFieldSetLiteSchema) r9
            r9.getClass()
            androidx.datastore.preferences.protobuf.GeneratedMessageLite r10 = (androidx.datastore.preferences.protobuf.GeneratedMessageLite) r10
            androidx.datastore.preferences.protobuf.UnknownFieldSetLite r9 = r10.unknownFields
            boolean r10 = r9.isMutable
            if (r10 == 0) goto La6
            r9.isMutable = r2
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.MessageSchema.makeImmutable(java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0702 A[Catch: all -> 0x0507, TryCatch #5 {all -> 0x0507, blocks: (B:143:0x06fd, B:145:0x0702, B:146:0x0707, B:116:0x04fb, B:119:0x050a, B:120:0x0529, B:121:0x0547, B:122:0x0566, B:123:0x0588, B:124:0x05a7, B:125:0x05c0, B:126:0x05ea, B:127:0x05fb, B:128:0x061c, B:129:0x063b, B:130:0x0659, B:131:0x0678, B:132:0x0697, B:133:0x06b6, B:134:0x06d6, B:138:0x06f5), top: B:172:0x06fd }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x072d A[LOOP:3: B:156:0x072b->B:157:0x072d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x070e A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mergeFrom(java.lang.Object r21, androidx.datastore.preferences.protobuf.CodedInputStreamReader r22, androidx.datastore.preferences.protobuf.ExtensionRegistryLite r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2010
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.MessageSchema.mergeFrom(java.lang.Object, androidx.datastore.preferences.protobuf.CodedInputStreamReader, androidx.datastore.preferences.protobuf.ExtensionRegistryLite):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a0, code lost:
    
        r9.put(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a3, code lost:
    
        r0.popLimit(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a6, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mergeMap(java.lang.Object r8, int r9, java.lang.Object r10, androidx.datastore.preferences.protobuf.ExtensionRegistryLite r11, androidx.datastore.preferences.protobuf.CodedInputStreamReader r12) throws androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException {
        /*
            r7 = this;
            int r9 = r7.typeAndOffsetAt(r9)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r9 = r9 & r0
            long r0 = (long) r9
            java.lang.Object r9 = androidx.datastore.preferences.protobuf.UnsafeUtil.getObject(r8, r0)
            androidx.datastore.preferences.protobuf.MapFieldSchemaLite r7 = r7.mapFieldSchema
            if (r9 != 0) goto L1e
            r7.getClass()
            androidx.datastore.preferences.protobuf.MapFieldLite r9 = androidx.datastore.preferences.protobuf.MapFieldLite.EMPTY_MAP_FIELD
            androidx.datastore.preferences.protobuf.MapFieldLite r9 = r9.mutableCopy()
            androidx.datastore.preferences.protobuf.UnsafeUtil.putObject(r8, r0, r9)
            goto L37
        L1e:
            r7.getClass()
            r2 = r9
            androidx.datastore.preferences.protobuf.MapFieldLite r2 = (androidx.datastore.preferences.protobuf.MapFieldLite) r2
            boolean r2 = r2.isMutable()
            if (r2 != 0) goto L37
            androidx.datastore.preferences.protobuf.MapFieldLite r2 = androidx.datastore.preferences.protobuf.MapFieldLite.EMPTY_MAP_FIELD
            androidx.datastore.preferences.protobuf.MapFieldLite r2 = r2.mutableCopy()
            androidx.datastore.preferences.protobuf.MapFieldSchemaLite.mergeFrom(r2, r9)
            androidx.datastore.preferences.protobuf.UnsafeUtil.putObject(r8, r0, r2)
            r9 = r2
        L37:
            r7.getClass()
            androidx.datastore.preferences.protobuf.MapFieldLite r9 = (androidx.datastore.preferences.protobuf.MapFieldLite) r9
            androidx.datastore.preferences.protobuf.MapEntryLite r10 = (androidx.datastore.preferences.protobuf.MapEntryLite) r10
            androidx.datastore.preferences.protobuf.MapEntryLite$Metadata r7 = r10.getMetadata()
            java.lang.String r8 = "Unable to parse map entry."
            r10 = 2
            r12.requireWireType(r10)
            androidx.datastore.preferences.protobuf.CodedInputStream r0 = r12.input
            int r1 = r0.readUInt32()
            int r1 = r0.pushLimit(r1)
            r7.getClass()
            androidx.datastore.preferences.PreferencesProto$Value r2 = r7.defaultValue
            java.lang.String r3 = ""
            r4 = r2
        L5a:
            int r5 = r12.getFieldNumber()     // Catch: java.lang.Throwable -> L7c
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r6) goto La0
            boolean r6 = r0.isAtEnd()     // Catch: java.lang.Throwable -> L7c
            if (r6 == 0) goto L6a
            goto La0
        L6a:
            r6 = 1
            if (r5 == r6) goto L8b
            if (r5 == r10) goto L80
            boolean r5 = r12.skipField()     // Catch: java.lang.Throwable -> L7c androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L7e
            if (r5 == 0) goto L76
            goto L5a
        L76:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r5 = new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L7c androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L7e
            r5.<init>(r8)     // Catch: java.lang.Throwable -> L7c androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L7e
            throw r5     // Catch: java.lang.Throwable -> L7c androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L7e
        L7c:
            r7 = move-exception
            goto La7
        L7e:
            r5 = move-exception
            goto L93
        L80:
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r5 = r7.valueType     // Catch: java.lang.Throwable -> L7c androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L7e
            java.lang.Class r6 = r2.getClass()     // Catch: java.lang.Throwable -> L7c androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L7e
            java.lang.Object r4 = r12.readField(r5, r6, r11)     // Catch: java.lang.Throwable -> L7c androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L7e
            goto L5a
        L8b:
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r5 = r7.keyType     // Catch: java.lang.Throwable -> L7c androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L7e
            r6 = 0
            java.lang.Object r3 = r12.readField(r5, r6, r6)     // Catch: java.lang.Throwable -> L7c androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L7e
            goto L5a
        L93:
            boolean r6 = r12.skipField()     // Catch: java.lang.Throwable -> L7c
            if (r6 == 0) goto L9a
            goto L5a
        L9a:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r7 = new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L7c
            r7.<init>(r5)     // Catch: java.lang.Throwable -> L7c
            throw r7     // Catch: java.lang.Throwable -> L7c
        La0:
            r9.put(r3, r4)     // Catch: java.lang.Throwable -> L7c
            r0.popLimit(r1)
            return
        La7:
            r0.popLimit(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.MessageSchema.mergeMap(java.lang.Object, int, java.lang.Object, androidx.datastore.preferences.protobuf.ExtensionRegistryLite, androidx.datastore.preferences.protobuf.CodedInputStreamReader):void");
    }

    public final void mergeMessage(Object obj, Object obj2, int i) {
        if (isFieldPresent(obj2, i)) {
            long jTypeAndOffsetAt = typeAndOffsetAt(i) & 1048575;
            Unsafe unsafe = UNSAFE;
            Object object = unsafe.getObject(obj2, jTypeAndOffsetAt);
            if (object == null) {
                Internal$$ExternalSyntheticBUOutline0.m("Source subfield ", this.buffer[i], " is present but null: ", obj2);
                return;
            }
            Schema messageFieldSchema = getMessageFieldSchema(i);
            if (!isFieldPresent(obj, i)) {
                if (isMutable(object)) {
                    GeneratedMessageLite generatedMessageLiteNewInstance = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(generatedMessageLiteNewInstance, object);
                    unsafe.putObject(obj, jTypeAndOffsetAt, generatedMessageLiteNewInstance);
                } else {
                    unsafe.putObject(obj, jTypeAndOffsetAt, object);
                }
                setFieldPresent(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jTypeAndOffsetAt);
            if (!isMutable(object2)) {
                GeneratedMessageLite generatedMessageLiteNewInstance2 = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(generatedMessageLiteNewInstance2, object2);
                unsafe.putObject(obj, jTypeAndOffsetAt, generatedMessageLiteNewInstance2);
                object2 = generatedMessageLiteNewInstance2;
            }
            messageFieldSchema.mergeFrom(object2, object);
        }
    }

    public final void mergeOneofMessage(Object obj, Object obj2, int i) {
        int[] iArr = this.buffer;
        int i2 = iArr[i];
        if (isOneofPresent(obj2, i2, i)) {
            long jTypeAndOffsetAt = typeAndOffsetAt(i) & 1048575;
            Unsafe unsafe = UNSAFE;
            Object object = unsafe.getObject(obj2, jTypeAndOffsetAt);
            if (object == null) {
                Internal$$ExternalSyntheticBUOutline0.m("Source subfield ", iArr[i], " is present but null: ", obj2);
                return;
            }
            Schema messageFieldSchema = getMessageFieldSchema(i);
            if (!isOneofPresent(obj, i2, i)) {
                if (isMutable(object)) {
                    GeneratedMessageLite generatedMessageLiteNewInstance = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(generatedMessageLiteNewInstance, object);
                    unsafe.putObject(obj, jTypeAndOffsetAt, generatedMessageLiteNewInstance);
                } else {
                    unsafe.putObject(obj, jTypeAndOffsetAt, object);
                }
                setOneofPresent(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jTypeAndOffsetAt);
            if (!isMutable(object2)) {
                GeneratedMessageLite generatedMessageLiteNewInstance2 = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(generatedMessageLiteNewInstance2, object2);
                unsafe.putObject(obj, jTypeAndOffsetAt, generatedMessageLiteNewInstance2);
                object2 = generatedMessageLiteNewInstance2;
            }
            messageFieldSchema.mergeFrom(object2, object);
        }
    }

    public final Object mutableMessageFieldForMerge(Object obj, int i) {
        Schema messageFieldSchema = getMessageFieldSchema(i);
        long jTypeAndOffsetAt = typeAndOffsetAt(i) & 1048575;
        if (!isFieldPresent(obj, i)) {
            return messageFieldSchema.newInstance();
        }
        Object object = UNSAFE.getObject(obj, jTypeAndOffsetAt);
        if (isMutable(object)) {
            return object;
        }
        GeneratedMessageLite generatedMessageLiteNewInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(generatedMessageLiteNewInstance, object);
        }
        return generatedMessageLiteNewInstance;
    }

    public final Object mutableOneofMessageFieldForMerge(Object obj, int i, int i2) {
        Schema messageFieldSchema = getMessageFieldSchema(i2);
        if (!isOneofPresent(obj, i, i2)) {
            return messageFieldSchema.newInstance();
        }
        Object object = UNSAFE.getObject(obj, typeAndOffsetAt(i2) & 1048575);
        if (isMutable(object)) {
            return object;
        }
        GeneratedMessageLite generatedMessageLiteNewInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(generatedMessageLiteNewInstance, object);
        }
        return generatedMessageLiteNewInstance;
    }

    @Override // androidx.datastore.preferences.protobuf.Schema
    public final GeneratedMessageLite newInstance() {
        NewInstanceSchemaLite newInstanceSchemaLite = this.newInstanceSchema;
        MessageLite messageLite = this.defaultInstance;
        newInstanceSchemaLite.getClass();
        return ((GeneratedMessageLite) messageLite).newMutableInstance$1();
    }

    public final int positionForFieldNumber(int i) {
        if (i < this.minFieldNumber || i > this.maxFieldNumber) {
            return -1;
        }
        int[] iArr = this.buffer;
        int length = (iArr.length / 3) - 1;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final void readGroupList(Object obj, long j, CodedInputStreamReader codedInputStreamReader, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int tag;
        this.listFieldSchema.getClass();
        Internal.ProtobufList protobufListMutableListAt = ListFieldSchemaLite.mutableListAt(j, obj);
        CodedInputStream codedInputStream = codedInputStreamReader.input;
        int i = codedInputStreamReader.tag;
        if ((i & 7) != 3) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            GeneratedMessageLite generatedMessageLiteNewInstance = schema.newInstance();
            codedInputStreamReader.mergeGroupFieldInternal(generatedMessageLiteNewInstance, schema, extensionRegistryLite);
            schema.makeImmutable(generatedMessageLiteNewInstance);
            protobufListMutableListAt.add(generatedMessageLiteNewInstance);
            if (codedInputStream.isAtEnd() || codedInputStreamReader.nextTag != 0) {
                return;
            } else {
                tag = codedInputStream.readTag();
            }
        } while (tag == i);
        codedInputStreamReader.nextTag = tag;
    }

    public final void readMessageList(Object obj, int i, CodedInputStreamReader codedInputStreamReader, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        int tag;
        this.listFieldSchema.getClass();
        Internal.ProtobufList protobufListMutableListAt = ListFieldSchemaLite.mutableListAt(i & 1048575, obj);
        CodedInputStream codedInputStream = codedInputStreamReader.input;
        int i2 = codedInputStreamReader.tag;
        if ((i2 & 7) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            GeneratedMessageLite generatedMessageLiteNewInstance = schema.newInstance();
            codedInputStreamReader.mergeMessageFieldInternal(generatedMessageLiteNewInstance, schema, extensionRegistryLite);
            schema.makeImmutable(generatedMessageLiteNewInstance);
            protobufListMutableListAt.add(generatedMessageLiteNewInstance);
            if (codedInputStream.isAtEnd() || codedInputStreamReader.nextTag != 0) {
                return;
            } else {
                tag = codedInputStream.readTag();
            }
        } while (tag == i2);
        codedInputStreamReader.nextTag = tag;
    }

    public final void readString(int i, CodedInputStreamReader codedInputStreamReader, Object obj) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if ((536870912 & i) != 0) {
            codedInputStreamReader.requireWireType(2);
            UnsafeUtil.putObject(obj, i & 1048575, codedInputStreamReader.input.readStringRequireUtf8());
        } else if (!this.lite) {
            UnsafeUtil.putObject(obj, i & 1048575, codedInputStreamReader.readBytes());
        } else {
            codedInputStreamReader.requireWireType(2);
            UnsafeUtil.putObject(obj, i & 1048575, codedInputStreamReader.input.readString());
        }
    }

    public final void readStringList(int i, CodedInputStreamReader codedInputStreamReader, Object obj) throws InvalidProtocolBufferException.InvalidWireTypeException {
        boolean z = (536870912 & i) != 0;
        ListFieldSchemaLite listFieldSchemaLite = this.listFieldSchema;
        if (z) {
            listFieldSchemaLite.getClass();
            codedInputStreamReader.readStringListInternal(ListFieldSchemaLite.mutableListAt(i & 1048575, obj), true);
        } else {
            listFieldSchemaLite.getClass();
            codedInputStreamReader.readStringListInternal(ListFieldSchemaLite.mutableListAt(i & 1048575, obj), false);
        }
    }

    public final void setFieldPresent(Object obj, int i) {
        int i2 = this.buffer[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        UnsafeUtil.putInt(obj, j, (1 << (i2 >>> 20)) | UnsafeUtil.getInt(obj, j));
    }

    public final void setOneofPresent(Object obj, int i, int i2) {
        UnsafeUtil.putInt(obj, this.buffer[i2 + 2] & 1048575, i);
    }

    public final int typeAndOffsetAt(int i) {
        return this.buffer[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x032f A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void writeTo(java.lang.Object r31, androidx.datastore.preferences.protobuf.CodedOutputStreamWriter r32) {
        /*
            Method dump skipped, instructions count: 2604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.MessageSchema.writeTo(java.lang.Object, androidx.datastore.preferences.protobuf.CodedOutputStreamWriter):void");
    }

    public final boolean isFieldPresent(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return isFieldPresent(obj, i);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    @Override // androidx.datastore.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mergeFrom(java.lang.Object r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.MessageSchema.mergeFrom(java.lang.Object, java.lang.Object):void");
    }
}
