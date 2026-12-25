package com.google.protobuf;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.ui.node.LayoutNode$$ExternalSyntheticOutline0;
import com.google.protobuf.DescriptorProtos;
import com.google.protobuf.Descriptors;
import com.google.protobuf.GeneratedMessage;
import com.google.protobuf.JavaFeaturesProto;
import java.util.Iterator;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class GeneratorNames {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.protobuf.GeneratorNames$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$JavaFeaturesProto$JavaFeatures$NestInFileClassFeature$NestInFileClass;

        static {
            int[] iArr = new int[JavaFeaturesProto.JavaFeatures.NestInFileClassFeature.NestInFileClass.values().length];
            $SwitchMap$com$google$protobuf$JavaFeaturesProto$JavaFeatures$NestInFileClassFeature$NestInFileClass = iArr;
            try {
                iArr[JavaFeaturesProto.JavaFeatures.NestInFileClassFeature.NestInFileClass.YES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$JavaFeaturesProto$JavaFeatures$NestInFileClassFeature$NestInFileClass[JavaFeaturesProto.JavaFeatures.NestInFileClassFeature.NestInFileClass.NO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$JavaFeaturesProto$JavaFeatures$NestInFileClassFeature$NestInFileClass[JavaFeaturesProto.JavaFeatures.NestInFileClassFeature.NestInFileClass.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private GeneratorNames() {
    }

    public static String getBytecodeClassName(Descriptors.ServiceDescriptor serviceDescriptor) {
        return DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder(), getClassFullName(getClassNameWithoutPackage(serviceDescriptor), serviceDescriptor.getFile(), !getNestInFileClass(serviceDescriptor)), "");
    }

    private static String getClassFullName(String str, Descriptors.FileDescriptor fileDescriptor, boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(getFileJavaPackage(fileDescriptor.mo9606toProto()));
            if (sb.length() > 0) {
                sb.append(".");
            }
        } else {
            sb.append(joinPackage(getFileJavaPackage(fileDescriptor.mo9606toProto()), getFileClassName(fileDescriptor)));
            if (sb.length() > 0) {
                sb.append("$");
            }
        }
        sb.append(str.replace('.', '$'));
        return sb.toString();
    }

    public static String getClassNameWithoutPackage(Descriptors.EnumDescriptor enumDescriptor) {
        Descriptors.Descriptor containingType = enumDescriptor.getContainingType();
        return containingType == null ? enumDescriptor.getName() : joinPackage(getClassNameWithoutPackage(containingType), enumDescriptor.getName());
    }

    public static String getDefaultFileClassName(DescriptorProtos.FileDescriptorProtoOrBuilder fileDescriptorProtoOrBuilder, boolean z) {
        String name = fileDescriptorProtoOrBuilder.getName();
        String strUnderscoresToCamelCase = underscoresToCamelCase(stripProto(name.substring(name.lastIndexOf(47) + 1)));
        return z ? strUnderscoresToCamelCase : Bundler$$ExternalSyntheticOutline0.m(strUnderscoresToCamelCase, "Proto");
    }

    public static String getDefaultJavaPackage(DescriptorProtos.FileOptions fileOptions, String str) {
        return fileOptions.hasJavaPackage() ? fileOptions.getJavaPackage() : str;
    }

    public static String getFileClassName(Descriptors.FileDescriptor fileDescriptor) {
        return getFileClassNameImpl(fileDescriptor.mo9606toProto(), (JavaFeaturesProto.JavaFeatures) fileDescriptor.getFeatures().getExtension((GeneratedMessage.GeneratedExtension) JavaFeaturesProto.java_));
    }

    private static String getFileClassNameImpl(DescriptorProtos.FileDescriptorProtoOrBuilder fileDescriptorProtoOrBuilder, JavaFeaturesProto.JavaFeatures javaFeatures) {
        if (fileDescriptorProtoOrBuilder.getOptions().hasJavaOuterClassname()) {
            return fileDescriptorProtoOrBuilder.getOptions().getJavaOuterClassname();
        }
        String defaultFileClassName = getDefaultFileClassName(fileDescriptorProtoOrBuilder, javaFeatures.getUseOldOuterClassnameDefault());
        return (javaFeatures.getUseOldOuterClassnameDefault() && hasConflictingClassName(fileDescriptorProtoOrBuilder, defaultFileClassName)) ? Bundler$$ExternalSyntheticOutline0.m(defaultFileClassName, "OuterClass") : defaultFileClassName;
    }

    public static String getFileJavaPackage(DescriptorProtos.FileDescriptorProtoOrBuilder fileDescriptorProtoOrBuilder) {
        return getProto2ApiDefaultJavaPackage(fileDescriptorProtoOrBuilder.getOptions(), fileDescriptorProtoOrBuilder.getPackage());
    }

    private static boolean getNestInFileClass(Descriptors.FileDescriptor fileDescriptor, JavaFeaturesProto.JavaFeatures javaFeatures) {
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$JavaFeaturesProto$JavaFeatures$NestInFileClassFeature$NestInFileClass[javaFeatures.getNestInFileClass().ordinal()];
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        if (i == 3) {
            return !fileDescriptor.getOptions().getJavaMultipleFiles();
        }
        Path$$ExternalSyntheticBUOutline0.m("Java features are not resolved");
        return false;
    }

    public static String getProto2ApiDefaultJavaPackage(DescriptorProtos.FileOptions fileOptions, String str) {
        return getDefaultJavaPackage(fileOptions, str);
    }

    public static String getQualifiedClassName(Descriptors.Descriptor descriptor) {
        return getQualifiedFromBytecodeClassName(getBytecodeClassName(descriptor));
    }

    public static String getQualifiedFromBytecodeClassName(String str) {
        return str.replace('$', '.');
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T extends Message> T getResolvedFileFeatures(GeneratedMessage.GeneratedExtension<DescriptorProtos.FeatureSet, T> generatedExtension, DescriptorProtos.FileDescriptorProtoOrBuilder fileDescriptorProtoOrBuilder) {
        DescriptorProtos.Edition edition = fileDescriptorProtoOrBuilder.getSyntax().equals("proto3") ? DescriptorProtos.Edition.EDITION_PROTO3 : !fileDescriptorProtoOrBuilder.hasEdition() ? DescriptorProtos.Edition.EDITION_PROTO2 : fileDescriptorProtoOrBuilder.getEdition();
        DescriptorProtos.FeatureSet features = fileDescriptorProtoOrBuilder.getOptions().getFeatures();
        if (features.getUnknownFields().hasField(generatedExtension.getNumber())) {
            ExtensionRegistry extensionRegistryNewInstance = ExtensionRegistry.newInstance();
            extensionRegistryNewInstance.add((GeneratedMessage.GeneratedExtension<?, ?>) generatedExtension);
            try {
                features = ((DescriptorProtos.FeatureSet.Builder) DescriptorProtos.FeatureSet.newBuilder().mergeFrom(features.getUnknownFields().toByteString(), (ExtensionRegistryLite) extensionRegistryNewInstance)).build();
            } catch (InvalidProtocolBufferException e) {
                throw new IllegalArgumentException("Failed to parse features", e);
            }
        }
        return (T) ((Message) Descriptors.getEditionDefaults(edition).getExtension((GeneratedMessage.GeneratedExtension) generatedExtension)).toBuilder().mergeFrom((Message) features.getExtension((GeneratedMessage.GeneratedExtension) generatedExtension)).build();
    }

    private static boolean hasConflictingClassName(DescriptorProtos.FileDescriptorProtoOrBuilder fileDescriptorProtoOrBuilder, String str) {
        Iterator<DescriptorProtos.EnumDescriptorProto> it = fileDescriptorProtoOrBuilder.getEnumTypeList().iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().getName())) {
                return true;
            }
        }
        Iterator<DescriptorProtos.ServiceDescriptorProto> it2 = fileDescriptorProtoOrBuilder.getServiceList().iterator();
        while (it2.hasNext()) {
            if (str.equals(it2.next().getName())) {
                return true;
            }
        }
        Iterator<DescriptorProtos.DescriptorProto> it3 = fileDescriptorProtoOrBuilder.getMessageTypeList().iterator();
        while (it3.hasNext()) {
            if (hasConflictingClassName(it3.next(), str)) {
                return true;
            }
        }
        return false;
    }

    public static String joinPackage(String str, String str2) {
        if (str.isEmpty()) {
            return str2;
        }
        if (str2.isEmpty()) {
            return str;
        }
        return str + '.' + str2;
    }

    public static String stripPackageName(String str, Descriptors.FileDescriptor fileDescriptor) {
        return fileDescriptor.getPackage().isEmpty() ? str : str.substring(fileDescriptor.getPackage().length() + 1);
    }

    private static String stripProto(String str) {
        return str.endsWith(".protodevel") ? LayoutNode$$ExternalSyntheticOutline0.m(11, 0, str) : str.endsWith(".proto") ? LayoutNode$$ExternalSyntheticOutline0.m(6, 0, str) : str;
    }

    public static String underscoresToCamelCase(String str, boolean z) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if ('a' > cCharAt || cCharAt > 'z') {
                if ('A' > cCharAt || cCharAt > 'Z') {
                    if ('0' <= cCharAt && cCharAt <= '9') {
                        sb.append(cCharAt);
                    }
                    z = true;
                } else if (i != 0 || z) {
                    sb.append(cCharAt);
                } else {
                    sb.append((char) (cCharAt + ' '));
                }
            } else if (z) {
                sb.append((char) (cCharAt - ' '));
            } else {
                sb.append(cCharAt);
            }
            z = false;
        }
        return sb.toString();
    }

    public static String getQualifiedClassName(Descriptors.EnumDescriptor enumDescriptor) {
        return getQualifiedFromBytecodeClassName(getBytecodeClassName(enumDescriptor));
    }

    public static String getQualifiedClassName(Descriptors.ServiceDescriptor serviceDescriptor) {
        return getQualifiedFromBytecodeClassName(getBytecodeClassName(serviceDescriptor));
    }

    public static String getFileJavaPackage(Descriptors.FileDescriptor fileDescriptor) {
        return getProto2ApiDefaultJavaPackage(fileDescriptor.getOptions(), fileDescriptor.getPackage());
    }

    public static String getFileClassName(DescriptorProtos.FileDescriptorProtoOrBuilder fileDescriptorProtoOrBuilder) {
        return getFileClassNameImpl(fileDescriptorProtoOrBuilder, (JavaFeaturesProto.JavaFeatures) getResolvedFileFeatures(JavaFeaturesProto.java_, fileDescriptorProtoOrBuilder));
    }

    public static String getClassNameWithoutPackage(Descriptors.Descriptor descriptor) {
        return stripPackageName(descriptor.getFullName(), descriptor.getFile());
    }

    public static String getClassNameWithoutPackage(Descriptors.ServiceDescriptor serviceDescriptor) {
        return stripPackageName(serviceDescriptor.getFullName(), serviceDescriptor.getFile());
    }

    public static String getBytecodeClassName(Descriptors.EnumDescriptor enumDescriptor) {
        return getClassFullName(getClassNameWithoutPackage(enumDescriptor), enumDescriptor.getFile(), !getNestInFileClass(enumDescriptor));
    }

    public static String getBytecodeClassName(Descriptors.Descriptor descriptor) {
        return getClassFullName(getClassNameWithoutPackage(descriptor), descriptor.getFile(), !getNestInFileClass(descriptor));
    }

    public static boolean getNestInFileClass(Descriptors.Descriptor descriptor) {
        return getNestInFileClass(descriptor.getFile(), (JavaFeaturesProto.JavaFeatures) descriptor.getFeatures().getExtension((GeneratedMessage.GeneratedExtension) JavaFeaturesProto.java_));
    }

    public static boolean getNestInFileClass(Descriptors.EnumDescriptor enumDescriptor) {
        return getNestInFileClass(enumDescriptor.getFile(), (JavaFeaturesProto.JavaFeatures) enumDescriptor.getFeatures().getExtension((GeneratedMessage.GeneratedExtension) JavaFeaturesProto.java_));
    }

    private static boolean getNestInFileClass(Descriptors.ServiceDescriptor serviceDescriptor) {
        return getNestInFileClass(serviceDescriptor.getFile(), (JavaFeaturesProto.JavaFeatures) serviceDescriptor.getFeatures().getExtension((GeneratedMessage.GeneratedExtension) JavaFeaturesProto.java_));
    }

    public static String underscoresToCamelCase(String str) {
        return underscoresToCamelCase(str, true);
    }

    private static boolean hasConflictingClassName(DescriptorProtos.DescriptorProto descriptorProto, String str) {
        if (str.equals(descriptorProto.getName())) {
            return true;
        }
        Iterator<DescriptorProtos.EnumDescriptorProto> it = descriptorProto.getEnumTypeList().iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().getName())) {
                return true;
            }
        }
        Iterator<DescriptorProtos.DescriptorProto> it2 = descriptorProto.getNestedTypeList().iterator();
        while (it2.hasNext()) {
            if (hasConflictingClassName(it2.next(), str)) {
                return true;
            }
        }
        return false;
    }
}
