package org.ukiba.ko_pulumi
package azurenative

object education_ext:
  extension (builder: com.pulumi.azurenative.education.LabArgs.Builder)
    /**
     * @param budgetPerStudent Default monetary cap for each student in this lab
     * @return builder
     */
    inline def budgetPerStudent(args: Endofunction[com.pulumi.azurenative.education.inputs.AmountArgs.Builder]):
        com.pulumi.azurenative.education.LabArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.education.inputs.AmountArgs.builder
      builder.budgetPerStudent(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.education.StudentArgs.Builder)
    /**
     * @param budget Student Budget
     * @return builder
     */
    inline def budget(args: Endofunction[com.pulumi.azurenative.education.inputs.AmountArgs.Builder]):
        com.pulumi.azurenative.education.StudentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.education.inputs.AmountArgs.builder
      builder.budget(args(argsBuilder).build)
