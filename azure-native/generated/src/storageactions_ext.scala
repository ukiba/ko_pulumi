package org.ukiba.ko_pulumi
package azurenative

object storageactions_ext:
  extension (builder: com.pulumi.azurenative.storageactions.StorageTaskArgs.Builder)
    /**
     * @param action The storage task action that is executed
     * @return builder
     */
    inline def action(args: Endofunction[com.pulumi.azurenative.storageactions.inputs.StorageTaskActionArgs.Builder]):
        com.pulumi.azurenative.storageactions.StorageTaskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storageactions.inputs.StorageTaskActionArgs.builder
      builder.action(args(argsBuilder).build)

    /**
     * @param identity The managed service identity of the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.storageactions.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.storageactions.StorageTaskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storageactions.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storageactions.inputs.ElseConditionArgs.Builder)
    /**
     * @param operations List of operations to execute in the else block
     * @return builder
     */
    inline def operations(args: Endofunction[com.pulumi.azurenative.storageactions.inputs.StorageTaskOperationArgs.Builder]*):
        com.pulumi.azurenative.storageactions.inputs.ElseConditionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storageactions.inputs.StorageTaskOperationArgs.builder
      builder.operations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.storageactions.inputs.IfConditionArgs.Builder)
    /**
     * @param operations List of operations to execute when the condition predicate satisfies.
     * @return builder
     */
    inline def operations(args: Endofunction[com.pulumi.azurenative.storageactions.inputs.StorageTaskOperationArgs.Builder]*):
        com.pulumi.azurenative.storageactions.inputs.IfConditionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storageactions.inputs.StorageTaskOperationArgs.builder
      builder.operations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.storageactions.inputs.StorageTaskActionArgs.Builder)
    /**
     * @param else_ The else block of storage task operation
     * @return builder
     */
    inline def else_(args: Endofunction[com.pulumi.azurenative.storageactions.inputs.ElseConditionArgs.Builder]):
        com.pulumi.azurenative.storageactions.inputs.StorageTaskActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storageactions.inputs.ElseConditionArgs.builder
      builder.else_(args(argsBuilder).build)

    /**
     * @param if_ The if block of storage task operation
     * @return builder
     */
    inline def if_(args: Endofunction[com.pulumi.azurenative.storageactions.inputs.IfConditionArgs.Builder]):
        com.pulumi.azurenative.storageactions.inputs.StorageTaskActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storageactions.inputs.IfConditionArgs.builder
      builder.if_(args(argsBuilder).build)
