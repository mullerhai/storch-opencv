package torch.opencv.core.model.mats

import torch.opencv.core.model.Scalar
import org.bytedeco.opencv.global.opencv_core

import scala.reflect.ClassTag

trait MatExprExpressions[T <: AnyVal] {
  self: MatExpr[T] =>

  def add(other: Mat[? <: AnyVal])(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.add(self,other))

  def add(other: Scalar)(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.add(self,other))

  def add(other: MatExpr[? <: AnyVal])(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.add(self,other))

  def +(other: Mat[? <: AnyVal])(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.add(self,other))

  def +(other: Scalar)(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.add(self,other))

  def +(other: MatExpr[? <: AnyVal])(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.add(self,other))

  def subtract(other: Mat[? <: AnyVal])(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.subtract(self,other))

  def subtract(other: Scalar)(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.subtract(self,other))

  def subtract(other: MatExpr[? <: AnyVal])(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.subtract(self,other))

  def -(other: Mat[? <: AnyVal])(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.subtract(self,other))

  def -(other: Scalar)(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.subtract(self,other))

  def -(other: MatExpr[? <: AnyVal])(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.subtract(self,other))

  def unary_-(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] = new MatExpr(opencv_core.subtract(self))

  def multiply(other: Mat[? <: AnyVal])(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.multiply(self,other))

  def multiply(other: Double)(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.multiply(self,other))

  def multiply(other: MatExpr[? <: AnyVal])(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.multiply(self,other))

  def *(other: Mat[? <: AnyVal])(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.multiply(self,other))

  def *(other: Double)(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.multiply(self,other))

  def *(other: MatExpr[? <: AnyVal])(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.multiply(self,other))

  def divide(other: Mat[? <: AnyVal])(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.divide(self,other))

  def divide(other: Double)(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.divide(self,other))

  def divide(other: MatExpr[? <: AnyVal])(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.divide(self,other))

  def /(other: Mat[? <: AnyVal])(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.divide(self,other))

  def /(other: Double)(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.divide(self,other))

  def /(other: MatExpr[? <: AnyVal])(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.divide(self,other))

  def abs(implicit matable: Matable[T], tag: ClassTag[T]): MatExpr[T] =
    new MatExpr(opencv_core.abs(self))

}
