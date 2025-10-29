package org.infinull.demolib;

import org.jetbrains.annotations.NotNull;

@SuppressWarnings("unused")
public class MathUtil
{
	public static Integer add(@NotNull Integer a, @NotNull Integer b)
	{
		return a + b;
	}

	public static Integer subtract(@NotNull Integer a, @NotNull Integer b)
	{
		return a - b;
	}

	public static Integer multiply(@NotNull Integer a, @NotNull Integer b)
	{
		return a * b;
	}

	public static Integer divide(@NotNull Integer a, @NotNull Integer b) throws IllegalArgumentException
	{
		if(b == 0)
		{
			throw new IllegalArgumentException("Division by zero is not allowed.");
		}
		return a / b;
	}

	public static Long add(@NotNull Long a, @NotNull Long b)
	{
		return a + b;
	}

	public static Long subtract(@NotNull Long a, @NotNull Long b)
	{
		return a - b;
	}

	public static Long multiply(@NotNull Long a, @NotNull Long b)
	{
		return a * b;
	}

	public static Long divide(@NotNull Long a, @NotNull Long b) throws IllegalArgumentException
	{
		if(b == 0)
		{
			throw new IllegalArgumentException("Division by zero is not allowed.");
		}
		return a / b;
	}

	public static Double add(@NotNull Double a, @NotNull Double b)
	{
		return a + b;
	}

	public static Double subtract(@NotNull Double a, @NotNull Double b)
	{
		return a - b;
	}

	public static Double multiply(@NotNull Double a, @NotNull Double b)
	{
		return a * b;
	}

	public static Double divide(@NotNull Double a, @NotNull Double b) throws IllegalArgumentException
	{
		if(b == 0.0)
		{
			throw new IllegalArgumentException("Division by zero is not allowed.");
		}
		return a / b;
	}

	public static Float add(@NotNull Float a, @NotNull Float b)
	{
		return a + b;
	}

	public static Float subtract(@NotNull Float a, @NotNull Float b)
	{
		return a - b;
	}

	public static Float multiply(@NotNull Float a, @NotNull Float b)
	{
		return a * b;
	}

	public static Float divide(@NotNull Float a, @NotNull Float b) throws IllegalArgumentException
	{
		if(b == 0.0f)
		{
			throw new IllegalArgumentException("Division by zero is not allowed.");
		}
		return a / b;
	}
}